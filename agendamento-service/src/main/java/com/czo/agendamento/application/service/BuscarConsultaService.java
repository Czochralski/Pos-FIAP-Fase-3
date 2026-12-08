package com.czo.agendamento.application.service;

import com.czo.agendamento.application.port.in.BuscarConsultaUseCase;
import com.czo.agendamento.application.port.out.ConsultaRepositoryPort;
import com.czo.agendamento.domain.exception.RecursoNaoEncontradoException;
import com.czo.agendamento.domain.model.Consulta;

public class BuscarConsultaService implements BuscarConsultaUseCase {

    private final ConsultaRepositoryPort consultas;

    public BuscarConsultaService(ConsultaRepositoryPort consultas) {
        this.consultas = consultas;
    }

    @Override
    public Consulta executar(Long consultaId) {
        return consultas.buscarPorId(consultaId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Consulta " + consultaId + " não encontrada"));
    }
}
