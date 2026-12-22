package com.czo.notificacao.adapter.out.persistence;

import com.czo.notificacao.adapter.out.persistence.repository.EventoProcessadoJpaRepository;
import com.czo.notificacao.application.port.out.EventoProcessadoRepositoryPort;
import java.time.Clock;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class EventoProcessadoPersistenceAdapter implements EventoProcessadoRepositoryPort {

    private final EventoProcessadoJpaRepository eventos;
    private final Clock clock;

    @Override
    @Transactional
    public boolean registrarSeNovo(UUID eventoId) {
        return eventos.inserirSeNovo(eventoId, LocalDateTime.now(clock)) == 1;
    }
}
