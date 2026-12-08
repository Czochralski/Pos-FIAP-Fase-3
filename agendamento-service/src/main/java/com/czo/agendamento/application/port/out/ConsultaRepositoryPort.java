package com.czo.agendamento.application.port.out;

import com.czo.agendamento.domain.model.Consulta;
import java.util.Optional;

public interface ConsultaRepositoryPort {
    Consulta salvar(Consulta consulta);
    Optional<Consulta> buscarPorId(Long id);
}
