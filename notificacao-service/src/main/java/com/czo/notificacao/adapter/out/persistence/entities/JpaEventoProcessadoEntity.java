package com.czo.notificacao.adapter.out.persistence.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "eventos_processados")
@Getter
@Setter
@NoArgsConstructor
public class JpaEventoProcessadoEntity {

    @Id
    @Column(name = "event_id")
    private UUID eventId;

    @Column(name = "processado_em", nullable = false)
    private LocalDateTime processadoEm;
}
