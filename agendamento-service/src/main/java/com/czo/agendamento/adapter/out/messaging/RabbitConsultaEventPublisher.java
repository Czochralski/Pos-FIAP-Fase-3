package com.czo.agendamento.adapter.out.messaging;

import com.czo.agendamento.application.port.out.ConsultaEventPublisherPort;
import com.czo.agendamento.domain.model.Consulta;
import com.czo.events.ConsultaEvent;
import com.czo.events.MensageriaConstantes;
import com.czo.events.TipoEvento;
import java.time.Clock;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.AmqpException;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class RabbitConsultaEventPublisher implements ConsultaEventPublisherPort {

    private final RabbitTemplate rabbitTemplate;
    private final Clock clock;

    @Override
    public void consultaCriada(Consulta consulta) {
        publicar(consulta, TipoEvento.CONSULTA_CRIADA, MensageriaConstantes.RK_CRIADA);
    }

    @Override
    public void consultaEditada(Consulta consulta) {
        publicar(consulta, TipoEvento.CONSULTA_EDITADA, MensageriaConstantes.RK_EDITADA);
    }

    @Override
    public void consultaCancelada(Consulta consulta) {
        publicar(consulta, TipoEvento.CONSULTA_CANCELADA, MensageriaConstantes.RK_CANCELADA);
    }

    private void publicar(Consulta consulta, TipoEvento tipo, String routingKey) {
        ConsultaEvent evento = paraEvento(consulta, tipo);
        try {
            rabbitTemplate.convertAndSend(MensageriaConstantes.EXCHANGE, routingKey, evento);
            log.info("Evento {} publicado: consulta={} eventId={}", tipo, consulta.getId(), evento.eventId());
        } catch (AmqpException ex) {
            log.error("Falha ao publicar evento {} da consulta {}", tipo, consulta.getId(), ex);
        }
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
