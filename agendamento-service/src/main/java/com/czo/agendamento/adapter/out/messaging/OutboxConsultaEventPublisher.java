package com.czo.agendamento.adapter.out.messaging;

import com.czo.agendamento.adapter.out.persistence.entities.JpaOutboxEventoEntity;
import com.czo.agendamento.adapter.out.persistence.repository.OutboxEventoJpaRepository;
import com.czo.agendamento.application.port.out.ConsultaEventPublisherPort;
import com.czo.agendamento.domain.model.Consulta;
import com.czo.events.ConsultaEvent;
import com.czo.events.MensageriaConstantes;
import com.czo.events.TipoEvento;
import java.time.Clock;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.json.JsonMapper;

/* Grava o evento na tabela de outbox em vez de enviá-lo ao RabbitMQ. O MANDATORY exige uma transação*/

@Slf4j
@Component
@RequiredArgsConstructor
@Transactional(propagation = Propagation.MANDATORY)
public class OutboxConsultaEventPublisher implements ConsultaEventPublisherPort {

    private final OutboxEventoJpaRepository outbox;
    private final JsonMapper jsonMapper;
    private final Clock clock;

    @Override
    public void consultaCriada(Consulta consulta) {
        registrar(consulta, TipoEvento.CONSULTA_CRIADA, MensageriaConstantes.RK_CRIADA);
    }

    @Override
    public void consultaEditada(Consulta consulta) {
        registrar(consulta, TipoEvento.CONSULTA_EDITADA, MensageriaConstantes.RK_EDITADA);
    }

    @Override
    public void consultaCancelada(Consulta consulta) {
        registrar(consulta, TipoEvento.CONSULTA_CANCELADA, MensageriaConstantes.RK_CANCELADA);
    }

    private void registrar(Consulta consulta, TipoEvento tipo, String routingKey) {
        ConsultaEvent evento = paraEvento(consulta, tipo);

        JpaOutboxEventoEntity registro = new JpaOutboxEventoEntity();
        registro.setEventId(evento.eventId());
        registro.setRoutingKey(routingKey);
        registro.setPayload(jsonMapper.writeValueAsString(evento));
        registro.setCriadoEm(LocalDateTime.now(clock));
        outbox.save(registro);

        log.info("Evento {} registrado na outbox: consulta={} eventId={}", tipo, consulta.getId(), evento.eventId());
    }

    private ConsultaEvent paraEvento(Consulta consulta, TipoEvento tipo) {
        return new ConsultaEvent(
                UUID.randomUUID(),
                tipo,
                consulta.getId(),
                consulta.getPaciente().id(),
                consulta.getPaciente().nome(),
                consulta.getPaciente().email(),
                consulta.getMedico().id(),
                consulta.getMedico().nome(),
                consulta.getDataHora(),
                consulta.getMotivo(),
                consulta.getObservacoes(),
                consulta.getStatus().name(),
                clock.instant());
    }
}
