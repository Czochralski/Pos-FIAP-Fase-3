package com.czo.agendamento.config;

import static com.czo.events.MensageriaConstantes.DLX;
import static com.czo.events.MensageriaConstantes.EXCHANGE;
import static com.czo.events.MensageriaConstantes.FILA_HISTORICO;
import static com.czo.events.MensageriaConstantes.FILA_HISTORICO_DLQ;
import static com.czo.events.MensageriaConstantes.FILA_NOTIFICACAO;
import static com.czo.events.MensageriaConstantes.FILA_NOTIFICACAO_DLQ;
import static com.czo.events.MensageriaConstantes.RK_TODAS;

import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Declarables;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.ExchangeBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    @Bean
    Declarables topologiaConsultas() {
        TopicExchange exchange = ExchangeBuilder.topicExchange(EXCHANGE).durable(true).build();
        DirectExchange dlx = ExchangeBuilder.directExchange(DLX).durable(true).build();

        Queue filaNotificacao = filaComDlq(FILA_NOTIFICACAO, FILA_NOTIFICACAO_DLQ);
        Queue filaNotificacaoDlq = QueueBuilder.durable(FILA_NOTIFICACAO_DLQ).build();
        Queue filaHistorico = filaComDlq(FILA_HISTORICO, FILA_HISTORICO_DLQ);
        Queue filaHistoricoDlq = QueueBuilder.durable(FILA_HISTORICO_DLQ).build();

        return new Declarables(
                exchange, dlx,
                filaNotificacao, filaNotificacaoDlq, filaHistorico, filaHistoricoDlq,
                BindingBuilder.bind(filaNotificacao).to(exchange).with(RK_TODAS),
                BindingBuilder.bind(filaHistorico).to(exchange).with(RK_TODAS),
                BindingBuilder.bind(filaNotificacaoDlq).to(dlx).with(FILA_NOTIFICACAO_DLQ),
                BindingBuilder.bind(filaHistoricoDlq).to(dlx).with(FILA_HISTORICO_DLQ));
    }

    @Bean
    MessageConverter jsonMessageConverter() {
        return new JacksonJsonMessageConverter();
    }

    private static Queue filaComDlq(String fila, String dlq) {
        return QueueBuilder.durable(fila)
                .deadLetterExchange(DLX)
                .deadLetterRoutingKey(dlq)
                .build();
    }
}
