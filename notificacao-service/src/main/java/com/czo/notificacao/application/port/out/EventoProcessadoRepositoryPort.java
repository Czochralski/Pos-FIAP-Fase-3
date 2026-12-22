package com.czo.notificacao.application.port.out;

import java.util.UUID;

public interface EventoProcessadoRepositoryPort {
    boolean registrarSeNovo(UUID eventoId);
}
