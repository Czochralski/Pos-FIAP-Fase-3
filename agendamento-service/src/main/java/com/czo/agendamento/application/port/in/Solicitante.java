package com.czo.agendamento.application.port.in;

import com.czo.agendamento.domain.model.Perfil;

public record Solicitante(Long id, Perfil perfil) {
}
