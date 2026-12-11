package com.czo.agendamento.application.port.in;

import com.czo.agendamento.domain.model.Consulta;

public interface CriarConsultaUseCase {
    Consulta executar(CriarConsultaCommand comando);
}
