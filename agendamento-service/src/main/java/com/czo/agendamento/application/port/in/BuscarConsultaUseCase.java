package com.czo.agendamento.application.port.in;

import com.czo.agendamento.domain.model.Consulta;

public interface BuscarConsultaUseCase {
    Consulta executar(Long consultaId, Solicitante solicitante);
}
