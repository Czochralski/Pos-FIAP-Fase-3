package com.czo.agendamento.adapter.out.persistence;

import com.czo.agendamento.adapter.out.persistence.repository.UsuarioJpaRepository;
import com.czo.agendamento.application.port.out.UsuarioRepositoryPort;
import com.czo.agendamento.domain.model.Usuario;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class UsuarioPersistenceAdapter implements UsuarioRepositoryPort {

    private final UsuarioJpaRepository usuarios;
    private final PersistenceMapper mapper;

    @Override
    @Transactional(readOnly = true)
    public Optional<Usuario> buscarPorId(Long id) {
        return usuarios.findById(id).map(mapper::toDomain);
    }
}
