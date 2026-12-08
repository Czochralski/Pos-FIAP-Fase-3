package com.czo.agendamento.adapter.out.persistence.repository;

import com.czo.agendamento.adapter.out.persistence.entities.JpaConsultaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConsultaJpaRepository extends JpaRepository<JpaConsultaEntity, Long> {
}
