package com.czo.agendamento.application.service;

import com.czo.agendamento.application.port.in.BuscarConsultaUseCase;
import com.czo.agendamento.application.port.in.Solicitante;
import com.czo.agendamento.application.port.out.ConsultaRepositoryPort;
import com.czo.agendamento.domain.exception.AcessoNegadoException;
import com.czo.agendamento.domain.exception.RecursoNaoEncontradoException;
import com.czo.agendamento.domain.model.Consulta;

public class BuscarConsultaService implements BuscarConsultaUseCase {

    private final ConsultaRepositoryPort consultas;

    public BuscarConsultaService(ConsultaRepositoryPort consultas) {
        this.consultas = consultas;
    }

    @Override
    public Consulta executar(Long consultaId, Solicitante solicitante) {
        Consulta consulta = consultas.buscarPorId(consultaId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Consulta " + consultaId + " não encontrada"));
        if (!consulta.podeSerVisualizadaPor(solicitante.id(), solicitante.perfil())) {
            throw new AcessoNegadoException("Paciente só pode visualizar as próprias consultas");
        }
        return consulta;
    }
}
