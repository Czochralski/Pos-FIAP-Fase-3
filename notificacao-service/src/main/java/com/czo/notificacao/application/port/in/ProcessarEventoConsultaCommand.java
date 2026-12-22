package com.czo.notificacao.application.port.in;

import com.czo.notificacao.domain.model.Consulta;
import com.czo.notificacao.domain.model.TipoNotificacao;
import java.util.UUID;

public record ProcessarEventoConsultaCommand(
        UUID eventoId,
        TipoNotificacao tipo,
        Consulta consulta
) {
}
