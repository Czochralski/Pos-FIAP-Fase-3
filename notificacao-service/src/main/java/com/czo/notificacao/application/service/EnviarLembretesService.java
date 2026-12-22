package com.czo.notificacao.application.service;

import com.czo.notificacao.application.port.in.EnviarLembretesUseCase;
import com.czo.notificacao.application.port.out.LembreteRepositoryPort;
import com.czo.notificacao.application.port.out.NotificadorPort;
import com.czo.notificacao.domain.exception.FalhaNoEnvioException;
import com.czo.notificacao.domain.model.Lembrete;
import com.czo.notificacao.domain.model.Notificacao;
import com.czo.notificacao.domain.model.TipoNotificacao;
import java.time.Clock;
import java.time.LocalDateTime;

public class EnviarLembretesService implements EnviarLembretesUseCase {

    private final LembreteRepositoryPort lembretes;
    private final NotificadorPort notificador;
    private final Clock clock;

    public EnviarLembretesService(LembreteRepositoryPort lembretes, NotificadorPort notificador, Clock clock) {
        this.lembretes = lembretes;
        this.notificador = notificador;
        this.clock = clock;
    }

    @Override
    public int executar() {
        LocalDateTime agora = LocalDateTime.now(clock);
        int enviados = 0;
        for (Lembrete lembrete : lembretes.buscarPendentesAte(agora)) {
            if (lembrete.getConsulta().jaOcorreu(agora)) {
                lembrete.expirar();
            } else if (enviar(lembrete)) {
                enviados++;
            }
            lembretes.salvar(lembrete);
        }
        return enviados;
    }

    private boolean enviar(Lembrete lembrete) {
        try {
            notificador.enviar(new Notificacao(TipoNotificacao.LEMBRETE, lembrete.getConsulta()));
            lembrete.registrarEnvio();
            return true;
        } catch (FalhaNoEnvioException ex) {
            lembrete.registrarFalha();
            return false;
        }
    }
}
