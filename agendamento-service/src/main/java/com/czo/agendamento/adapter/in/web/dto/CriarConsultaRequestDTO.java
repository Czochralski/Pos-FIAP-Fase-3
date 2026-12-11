package com.czo.agendamento.adapter.in.web.dto;

import com.czo.agendamento.application.port.in.CriarConsultaCommand;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

public record CriarConsultaRequestDTO(
        @NotNull Long pacienteId,
        @NotNull Long medicoId,
        @NotNull @Future LocalDateTime dataHora,
        @Size(max = 255) String motivo) {

    public CriarConsultaCommand toCommand() {
        return new CriarConsultaCommand(pacienteId, medicoId, dataHora, motivo);
    }
}
