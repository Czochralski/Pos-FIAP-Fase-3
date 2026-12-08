package com.czo.agendamento.application.service;

import com.czo.agendamento.application.port.in.CancelarConsultaUseCase;
import com.czo.agendamento.application.port.out.ConsultaRepositoryPort;
import com.czo.agendamento.domain.exception.RecursoNaoEncontradoException;
import com.czo.agendamento.domain.model.Consulta;
import java.time.Clock;
import java.time.LocalDateTime;

public class CancelarConsultaService implements CancelarConsultaUseCase {

    private final ConsultaRepositoryPort consultas;
    private final Clock clock;

    public CancelarConsultaService(ConsultaRepositoryPort consultas, Clock clock) {
        this.consultas = consultas;
        this.clock = clock;
    }

    @Override
    public Consulta executar(Long consultaId) {
        Consulta consulta = consultas.buscarPorId(consultaId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Consulta " + consultaId + " não encontrada"));

        consulta.cancelar(LocalDateTime.now(clock));

        return consultas.salvar(consulta);
    }
}
