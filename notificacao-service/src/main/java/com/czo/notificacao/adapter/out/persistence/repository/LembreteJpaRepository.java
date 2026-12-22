package com.czo.notificacao.adapter.out.persistence.repository;

import com.czo.notificacao.adapter.out.persistence.entities.JpaLembreteEntity;
import com.czo.notificacao.domain.model.StatusLembrete;
import jakarta.persistence.LockModeType;
import jakarta.persistence.QueryHint;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Limit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.QueryHints;

public interface LembreteJpaRepository extends JpaRepository<JpaLembreteEntity, Long> {

    String SKIP_LOCKED = "-2";

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<JpaLembreteEntity> findByConsultaId(Long consultaId);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @QueryHints(@QueryHint(name = "jakarta.persistence.lock.timeout", value = SKIP_LOCKED))
    List<JpaLembreteEntity> findByStatusAndEnviarEmLessThanEqualOrderByTentativasAscEnviarEmAsc(
            StatusLembrete status, LocalDateTime momento, Limit limite);
}
