package com.czo.notificacao.infrastructure.config;

import java.time.Duration;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "notificacao")
public record NotificacaoProperties(String remetente, Duration antecedencia) {
}
