package com.czo.notificacao.adapter.out.persistence.repository;

import com.czo.notificacao.adapter.out.persistence.entities.JpaEventoProcessadoEntity;
import java.time.LocalDateTime;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

public interface EventoProcessadoJpaRepository extends JpaRepository<JpaEventoProcessadoEntity, UUID> {

    @Modifying
    @Query(value = """
            INSERT INTO eventos_processados (event_id, processado_em)
            VALUES (:eventId, :processadoEm)
            ON CONFLICT (event_id) DO NOTHING
            """, nativeQuery = true)
    int inserirSeNovo(UUID eventId, LocalDateTime processadoEm);
}
