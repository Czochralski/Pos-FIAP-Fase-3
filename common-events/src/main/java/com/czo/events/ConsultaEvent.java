package com.czo.events;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.UUID;

public record ConsultaEvent(
        UUID eventId,
        TipoEvento tipo,
        Long consultaId,
        Long pacienteId,
        String pacienteNome,
        String pacienteEmail,
        Long medicoId,
        String medicoNome,
        LocalDateTime dataHora,
        String motivo,
        String observacoes,
        String status,
        Instant ocorridoEm) {
}
