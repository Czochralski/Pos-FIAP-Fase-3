package com.czo.agendamento.application.service;

import com.czo.agendamento.application.port.in.EditarConsultaCommand;
import com.czo.agendamento.application.port.in.EditarConsultaUseCase;
import com.czo.agendamento.application.port.out.ConsultaRepositoryPort;
import com.czo.agendamento.domain.exception.RecursoNaoEncontradoException;
import com.czo.agendamento.domain.model.Consulta;
import java.time.Clock;
import java.time.LocalDateTime;

public class EditarConsultaService implements EditarConsultaUseCase {

    private final ConsultaRepositoryPort consultas;
    private final Clock clock;

    public EditarConsultaService(ConsultaRepositoryPort consultas, Clock clock) {
        this.consultas = consultas;
        this.clock = clock;
    }

    @Override
    public Consulta executar(Long consultaId, EditarConsultaCommand comando) {
        Consulta consulta = consultas.buscarPorId(consultaId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Consulta " + consultaId + " não encontrada"));

        consulta.editar(comando.dataHora(), comando.motivo(), comando.observacoes(), LocalDateTime.now(clock));

        return consultas.salvar(consulta);
    }
}
