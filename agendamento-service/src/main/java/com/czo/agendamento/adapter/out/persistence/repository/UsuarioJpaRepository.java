package com.czo.agendamento.adapter.out.persistence.repository;

import com.czo.agendamento.adapter.out.persistence.entities.JpaUsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioJpaRepository extends JpaRepository<JpaUsuarioEntity, Long> {
}
