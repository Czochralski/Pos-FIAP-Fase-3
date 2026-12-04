package com.czo.historico.infrastructure.config;

import static com.czo.events.MensageriaConstantes.DLX;
import static com.czo.events.MensageriaConstantes.EXCHANGE;
import static com.czo.events.MensageriaConstantes.FILA_HISTORICO;
import static com.czo.events.MensageriaConstantes.FILA_HISTORICO_DLQ;
import static com.czo.events.MensageriaConstantes.RK_TODAS;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.ExchangeBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Fila própria do serviço de histórico, ligada ao exchange de consultas,
 * com dead letter queue para mensagens que falharem após as tentativas de retry.
 */
@Configuration
public class RabbitMQConfig {

    @Bean
    TopicExchange consultasExchange() {
        return ExchangeBuilder.topicExchange(EXCHANGE).durable(true).build();
    }

    @Bean
    DirectExchange consultasDlx() {
        return ExchangeBuilder.directExchange(DLX).durable(true).build();
    }

    @Bean
    Queue filaHistorico() {
        return QueueBuilder.durable(FILA_HISTORICO)
                .deadLetterExchange(DLX)
                .deadLetterRoutingKey(FILA_HISTORICO_DLQ)
                .build();
    }

    @Bean
    Queue filaHistoricoDlq() {
        return QueueBuilder.durable(FILA_HISTORICO_DLQ).build();
    }

    @Bean
    Binding bindingHistorico(Queue filaHistorico, TopicExchange consultasExchange) {
        return BindingBuilder.bind(filaHistorico).to(consultasExchange).with(RK_TODAS);
    }

    @Bean
    Binding bindingHistoricoDlq(Queue filaHistoricoDlq, DirectExchange consultasDlx) {
        return BindingBuilder.bind(filaHistoricoDlq).to(consultasDlx).with(FILA_HISTORICO_DLQ);
    }

    @Bean
    MessageConverter jsonMessageConverter() {
        return new JacksonJsonMessageConverter();
    }
}
