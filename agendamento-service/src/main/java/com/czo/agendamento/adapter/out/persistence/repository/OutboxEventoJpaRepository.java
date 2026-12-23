package com.czo.agendamento.adapter.out.persistence.repository;

import com.czo.agendamento.adapter.out.persistence.entities.JpaOutboxEventoEntity;
import jakarta.persistence.LockModeType;
import java.util.List;
import org.springframework.data.domain.Limit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

public interface OutboxEventoJpaRepository extends JpaRepository<JpaOutboxEventoEntity, Long> {

    /**
     * Sem SKIP LOCKED de propósito: com mais de uma instância, a segunda espera a primeira
     * terminar o lote, o que preserva a ordem dos eventos de uma mesma consulta.
     */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    List<JpaOutboxEventoEntity> findByPublicadoEmIsNullOrderById(Limit limite);
}
