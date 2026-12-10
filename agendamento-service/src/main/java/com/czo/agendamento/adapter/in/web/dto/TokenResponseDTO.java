package com.czo.agendamento.adapter.in.web.dto;

import com.czo.agendamento.adapter.in.security.JwtTokenService.TokenGerado;
import java.time.Instant;

public record TokenResponseDTO(String token, String tipo, Instant expiraEm) {

    public static TokenResponseDTO de(TokenGerado token) {
        return new TokenResponseDTO(token.valor(), "Bearer", token.expiraEm());
    }
}
