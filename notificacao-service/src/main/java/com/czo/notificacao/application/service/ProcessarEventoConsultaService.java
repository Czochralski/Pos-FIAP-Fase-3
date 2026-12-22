package com.czo.notificacao.application.service;

import com.czo.notificacao.application.port.in.ProcessarEventoConsultaCommand;
import com.czo.notificacao.application.port.in.ProcessarEventoConsultaUseCase;
import com.czo.notificacao.application.port.out.EventoProcessadoRepositoryPort;
import com.czo.notificacao.application.port.out.LembreteRepositoryPort;
import com.czo.notificacao.application.port.out.NotificadorPort;
import com.czo.notificacao.domain.model.Consulta;
import com.czo.notificacao.domain.model.Lembrete;
import com.czo.notificacao.domain.model.Notificacao;
import com.czo.notificacao.domain.model.TipoNotificacao;
import java.time.Clock;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Optional;

public class ProcessarEventoConsultaService implements ProcessarEventoConsultaUseCase {

    private final EventoProcessadoRepositoryPort eventos;
    private final LembreteRepositoryPort lembretes;
    private final NotificadorPort notificador;
    private final Duration antecedencia;
    private final Clock clock;

    public ProcessarEventoConsultaService(EventoProcessadoRepositoryPort eventos, LembreteRepositoryPort lembretes,
                                          NotificadorPort notificador, Duration antecedencia, Clock clock) {
        this.eventos = eventos;
        this.lembretes = lembretes;
        this.notificador = notificador;
        this.antecedencia = antecedencia;
        this.clock = clock;
    }

    @Override
    public void executar(ProcessarEventoConsultaCommand comando) {
        if (!eventos.registrarSeNovo(comando.eventoId())) {
            return;
        }

        Consulta consulta = comando.consulta();
        Optional<Lembrete> existente = lembretes.buscarPorConsulta(consulta.id());
        if (existente.filter(Lembrete::estaCancelado).isPresent()) {
            return;
        }

        Lembrete lembrete = existente.orElseGet(() -> Lembrete.programar(consulta, antecedencia));
        if (comando.tipo() == TipoNotificacao.CONSULTA_CANCELADA) {
            lembrete.cancelar();
        } else {
            lembrete.atualizar(consulta, antecedencia);
        }
        lembretes.salvar(lembrete);

        if (!consulta.jaOcorreu(LocalDateTime.now(clock))) {
            notificador.enviar(new Notificacao(comando.tipo(), consulta));
        }
    }
}
