package com.czo.notificacao.config;

import java.time.Duration;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "notificacao")
public record NotificacaoProperties(String remetente, Duration antecedencia, Duration intervalo) {
}
