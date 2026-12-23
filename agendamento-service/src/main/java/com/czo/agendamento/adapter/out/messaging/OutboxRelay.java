package com.czo.agendamento.adapter.out.messaging;

import com.czo.agendamento.adapter.out.persistence.entities.JpaOutboxEventoEntity;
import com.czo.agendamento.adapter.out.persistence.repository.OutboxEventoJpaRepository;
import com.czo.events.ConsultaEvent;
import com.czo.events.MensageriaConstantes;
import java.time.Clock;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.AmqpException;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.data.domain.Limit;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.json.JsonMapper;

/**
 * Publica no RabbitMQ os eventos pendentes da outbox. A entrega é "pelo menos uma vez": se a aplicação
 * cair entre a confirmação do broker e o commit, o evento é reenviado com o mesmo eventId.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class OutboxRelay {

    private static final Limit TAMANHO_LOTE = Limit.of(50);
    private static final long TIMEOUT_CONFIRMACAO_MS = 5_000;

    private final OutboxEventoJpaRepository outbox;
    private final RabbitTemplate rabbitTemplate;
    private final JsonMapper jsonMapper;
    private final Clock clock;

    @Transactional
    @Scheduled(fixedDelayString = "${outbox.intervalo}")
    public void publicarPendentes() {
        for (JpaOutboxEventoEntity registro : outbox.findByPublicadoEmIsNullOrderById(TAMANHO_LOTE)) {
            try {
                enviar(registro);
            } catch (AmqpException ex) {
                // Para no primeiro erro para manter a ordem; os pendentes ficam para a próxima execução.
                log.warn("RabbitMQ não confirmou o evento {}; nova tentativa em breve: {}",
                        registro.getEventId(), ex.getMessage());
                return;
            }
            registro.setPublicadoEm(LocalDateTime.now(clock));
            log.info("Evento publicado: eventId={} routingKey={}", registro.getEventId(), registro.getRoutingKey());
        }
    }

    private void enviar(JpaOutboxEventoEntity registro) {
        ConsultaEvent evento = jsonMapper.readValue(registro.getPayload(), ConsultaEvent.class);
        rabbitTemplate.invoke(canal -> {
            canal.convertAndSend(MensageriaConstantes.EXCHANGE, registro.getRoutingKey(), evento);
            canal.waitForConfirmsOrDie(TIMEOUT_CONFIRMACAO_MS);
            return null;
        });
    }
}
