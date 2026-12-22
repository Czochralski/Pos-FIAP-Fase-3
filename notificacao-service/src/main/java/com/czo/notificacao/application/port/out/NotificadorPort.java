package com.czo.notificacao.application.port.out;

import com.czo.notificacao.domain.model.Notificacao;

public interface NotificadorPort {
    void enviar(Notificacao notificacao);
}
