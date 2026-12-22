package com.czo.notificacao.adapter.out.mail;

import com.czo.notificacao.application.port.out.NotificadorPort;
import com.czo.notificacao.config.NotificacaoProperties;
import com.czo.notificacao.domain.exception.FalhaNoEnvioException;
import com.czo.notificacao.domain.model.Consulta;
import com.czo.notificacao.domain.model.Notificacao;
import com.czo.notificacao.domain.model.TipoNotificacao;
import java.time.format.DateTimeFormatter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class EmailNotificador implements NotificadorPort {

    private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy 'às' HH:mm");

    private final JavaMailSender mailSender;
    private final NotificacaoProperties props;

    @Override
    public void enviar(Notificacao notificacao) {
        Consulta consulta = notificacao.consulta();
        SimpleMailMessage email = new SimpleMailMessage();
        email.setFrom(props.remetente());
        email.setTo(consulta.pacienteEmail());
        email.setSubject(assunto(notificacao.tipo()));
        email.setText(corpo(notificacao.tipo(), consulta));
        try {
            mailSender.send(email);
            log.info("E-mail {} enviado: consulta={}", notificacao.tipo(), consulta.id());
        } catch (MailException ex) {
            log.warn("Falha ao enviar e-mail {} da consulta {}: {}", notificacao.tipo(), consulta.id(), ex.getMessage());
            throw new FalhaNoEnvioException("Falha ao enviar e-mail da consulta " + consulta.id(), ex);
        }
    }

    private String assunto(TipoNotificacao tipo) {
        return switch (tipo) {
            case CONSULTA_AGENDADA -> "Consulta agendada";
            case CONSULTA_ALTERADA -> "Consulta alterada";
            case CONSULTA_CANCELADA -> "Consulta cancelada";
            case LEMBRETE -> "Lembrete de consulta";
        };
    }

    private String corpo(TipoNotificacao tipo, Consulta consulta) {
        String mensagem = switch (tipo) {
            case CONSULTA_AGENDADA -> "Sua consulta foi agendada.";
            case CONSULTA_ALTERADA -> "Sua consulta foi alterada. Confira os dados atualizados.";
            case CONSULTA_CANCELADA -> "Sua consulta foi cancelada.";
            case LEMBRETE -> "Lembramos que você tem uma consulta marcada.";
        };
        return """
                Olá, %s!

                %s

                Médico: %s
                Data: %s
                """.formatted(consulta.pacienteNome(), mensagem, consulta.medicoNome(),
                consulta.dataHora().format(FORMATO_DATA));
    }
}
