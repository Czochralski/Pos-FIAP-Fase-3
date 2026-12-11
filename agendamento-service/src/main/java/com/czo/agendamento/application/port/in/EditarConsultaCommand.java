package com.czo.agendamento.application.port.in;

import java.time.LocalDateTime;

public record EditarConsultaCommand(
        LocalDateTime dataHora,
        String motivo,
        String observacoes
) {
}
