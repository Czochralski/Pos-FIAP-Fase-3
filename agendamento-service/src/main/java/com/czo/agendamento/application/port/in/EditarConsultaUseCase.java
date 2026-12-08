package com.czo.agendamento.application.port.in;

import com.czo.agendamento.domain.model.Consulta;

public interface EditarConsultaUseCase {
    Consulta executar(Long consultaId, EditarConsultaCommand comando);
}
