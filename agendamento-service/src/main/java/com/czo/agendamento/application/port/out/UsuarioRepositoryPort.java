package com.czo.agendamento.application.port.out;

import com.czo.agendamento.domain.model.Usuario;
import java.util.Optional;

public interface UsuarioRepositoryPort {
    Optional<Usuario> buscarPorId(Long id);
}
