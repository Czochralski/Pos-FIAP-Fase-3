package com.czo.notificacao.infrastructure.config;

import static com.czo.events.MensageriaConstantes.DLX;
import static com.czo.events.MensageriaConstantes.EXCHANGE;
import static com.czo.events.MensageriaConstantes.FILA_NOTIFICACAO;
import static com.czo.events.MensageriaConstantes.FILA_NOTIFICACAO_DLQ;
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
    Queue filaNotificacao() {
        return QueueBuilder.durable(FILA_NOTIFICACAO)
                .deadLetterExchange(DLX)
                .deadLetterRoutingKey(FILA_NOTIFICACAO_DLQ)
                .build();
    }

    @Bean
    Queue filaNotificacaoDlq() {
        return QueueBuilder.durable(FILA_NOTIFICACAO_DLQ).build();
    }

    @Bean
    Binding bindingNotificacao(Queue filaNotificacao, TopicExchange consultasExchange) {
        return BindingBuilder.bind(filaNotificacao).to(consultasExchange).with(RK_TODAS);
    }

    @Bean
    Binding bindingNotificacaoDlq(Queue filaNotificacaoDlq, DirectExchange consultasDlx) {
        return BindingBuilder.bind(filaNotificacaoDlq).to(consultasDlx).with(FILA_NOTIFICACAO_DLQ);
    }

    @Bean
    MessageConverter jsonMessageConverter() {
        return new JacksonJsonMessageConverter();
    }
}
