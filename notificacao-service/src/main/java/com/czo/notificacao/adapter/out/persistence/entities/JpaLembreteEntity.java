package com.czo.notificacao.adapter.out.persistence.entities;

import com.czo.notificacao.domain.model.StatusLembrete;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "lembretes")
@Getter
@Setter
@NoArgsConstructor
public class JpaLembreteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "consulta_id", nullable = false, unique = true)
    private Long consultaId;

    @Column(name = "paciente_nome", nullable = false)
    private String pacienteNome;

    @Column(name = "paciente_email", nullable = false)
    private String pacienteEmail;

    @Column(name = "medico_nome", nullable = false)
    private String medicoNome;

    @Column(name = "data_consulta", nullable = false)
    private LocalDateTime dataConsulta;

    @Column(name = "enviar_em", nullable = false)
    private LocalDateTime enviarEm;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusLembrete status;

    @Column(nullable = false)
    private int tentativas;
}
