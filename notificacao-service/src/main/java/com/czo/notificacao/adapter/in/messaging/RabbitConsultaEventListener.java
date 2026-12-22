package com.czo.notificacao.adapter.in.messaging;

import com.czo.events.ConsultaEvent;
import com.czo.events.MensageriaConstantes;
import com.czo.events.TipoEvento;
import com.czo.notificacao.application.port.in.ProcessarEventoConsultaCommand;
import com.czo.notificacao.application.port.in.ProcessarEventoConsultaUseCase;
import com.czo.notificacao.domain.model.Consulta;
import com.czo.notificacao.domain.model.TipoNotificacao;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Component
@RequiredArgsConstructor
public class RabbitConsultaEventListener {

    private final ProcessarEventoConsultaUseCase processarEvento;

    @Transactional
    @RabbitListener(queues = MensageriaConstantes.FILA_NOTIFICACAO)
    public void receber(ConsultaEvent evento) {
        log.info("Evento {} recebido: consulta={} eventId={}", evento.tipo(), evento.consultaId(), evento.eventId());
        processarEvento.executar(toCommand(evento));
    }

    private ProcessarEventoConsultaCommand toCommand(ConsultaEvent evento) {
        Consulta consulta = new Consulta(
                evento.consultaId(),
                evento.pacienteNome(),
                evento.pacienteEmail(),
                evento.medicoNome(),
                evento.dataHora());
        return new ProcessarEventoConsultaCommand(evento.eventId(), toTipoNotificacao(evento.tipo()), consulta);
    }

    private TipoNotificacao toTipoNotificacao(TipoEvento tipo) {
        return switch (tipo) {
            case CONSULTA_CRIADA -> TipoNotificacao.CONSULTA_AGENDADA;
            case CONSULTA_EDITADA -> TipoNotificacao.CONSULTA_ALTERADA;
            case CONSULTA_CANCELADA -> TipoNotificacao.CONSULTA_CANCELADA;
        };
    }
}
