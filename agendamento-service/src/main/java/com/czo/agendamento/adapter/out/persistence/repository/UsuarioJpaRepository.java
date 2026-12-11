package com.czo.agendamento.adapter.out.persistence.repository;

import com.czo.agendamento.adapter.out.persistence.entities.JpaUsuarioEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioJpaRepository extends JpaRepository<JpaUsuarioEntity, Long> {

    Optional<JpaUsuarioEntity> findByLogin(String login);
}
