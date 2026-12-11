package com.czo.agendamento.adapter.in.web.dto;

import com.czo.agendamento.application.port.in.EditarConsultaCommand;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

public record EditarConsultaRequestDTO(
        @NotNull LocalDateTime dataHora,
        @Size(max = 255) String motivo,
        String observacoes) {

    public EditarConsultaCommand toCommand() {
        return new EditarConsultaCommand(dataHora, motivo, observacoes);
    }
}
