package com.czo.notificacao.adapter.out.persistence;

import com.czo.notificacao.adapter.out.persistence.repository.LembreteJpaRepository;
import com.czo.notificacao.application.port.out.LembreteRepositoryPort;
import com.czo.notificacao.domain.model.Lembrete;
import com.czo.notificacao.domain.model.StatusLembrete;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Limit;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class LembretePersistenceAdapter implements LembreteRepositoryPort {

    private static final Limit TAMANHO_LOTE = Limit.of(50);

    private final LembreteJpaRepository lembretes;
    private final PersistenceMapper mapper;

    @Override
    @Transactional
    public Lembrete salvar(Lembrete lembrete) {
        return mapper.toDomain(lembretes.save(mapper.toEntity(lembrete)));
    }

    @Override
    @Transactional
    public Optional<Lembrete> buscarPorConsulta(Long consultaId) {
        return lembretes.findByConsultaId(consultaId).map(mapper::toDomain);
    }

    @Override
    @Transactional
    public List<Lembrete> buscarPendentesAte(LocalDateTime momento) {
        return lembretes.findByStatusAndEnviarEmLessThanEqualOrderByTentativasAscEnviarEmAsc(
                        StatusLembrete.PENDENTE, momento, TAMANHO_LOTE)
                .stream()
                .map(mapper::toDomain)
                .toList();
    }
}
