package com.czo.notificacao.application.port.out;

import com.czo.notificacao.domain.model.Lembrete;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface LembreteRepositoryPort {
    Lembrete salvar(Lembrete lembrete);
    Optional<Lembrete> buscarPorConsulta(Long consultaId);
    List<Lembrete> buscarPendentesAte(LocalDateTime momento);
}
