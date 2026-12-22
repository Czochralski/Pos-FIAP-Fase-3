package com.czo.notificacao.domain.model;

import java.time.LocalDateTime;

public record Consulta(
        Long id,
        String pacienteNome,
        String pacienteEmail,
        String medicoNome,
        LocalDateTime dataHora
) {

    public boolean jaOcorreu(LocalDateTime agora) {
        return !dataHora.isAfter(agora);
    }
}
