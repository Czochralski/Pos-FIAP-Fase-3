package com.czo.historico.infrastructure.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

/** Mesma chave do serviço de agendamento, que é quem emite o token. */
@ConfigurationProperties(prefix = "security.jwt")
public record JwtProperties(String secret) {
}
