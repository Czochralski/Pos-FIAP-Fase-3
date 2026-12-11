package com.czo.agendamento.application.port.in;

import java.time.LocalDateTime;

public record CriarConsultaCommand(
        Long pacienteId,
        Long medicoId,
        LocalDateTime dataHora,
        String motivo
) {
}
