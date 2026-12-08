package com.czo.agendamento.adapter.in.web.dto;

import com.czo.agendamento.domain.model.Consulta;
import com.czo.agendamento.domain.model.StatusConsulta;
import java.time.LocalDateTime;

public record ConsultaResponseDTO(
        Long id,
        Long pacienteId,
        String pacienteNome,
        Long medicoId,
        String medicoNome,
        LocalDateTime dataHora,
        String motivo,
        String observacoes,
        StatusConsulta status,
        LocalDateTime criadoEm,
        LocalDateTime atualizadoEm) {

    public static ConsultaResponseDTO de(Consulta consulta) {
        return new ConsultaResponseDTO(
                consulta.getId(),
                consulta.getPaciente().id(),
                consulta.getPaciente().nome(),
                consulta.getMedico().id(),
                consulta.getMedico().nome(),
                consulta.getDataHora(),
                consulta.getMotivo(),
                consulta.getObservacoes(),
                consulta.getStatus(),
                consulta.getCriadoEm(),
                consulta.getAtualizadoEm());
    }
}
