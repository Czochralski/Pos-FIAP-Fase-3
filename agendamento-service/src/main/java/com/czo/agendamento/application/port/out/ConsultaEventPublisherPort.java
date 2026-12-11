package com.czo.agendamento.application.port.out;

import com.czo.agendamento.domain.model.Consulta;

public interface ConsultaEventPublisherPort {

    void consultaCriada(Consulta consulta);

    void consultaEditada(Consulta consulta);

    void consultaCancelada(Consulta consulta);
}
