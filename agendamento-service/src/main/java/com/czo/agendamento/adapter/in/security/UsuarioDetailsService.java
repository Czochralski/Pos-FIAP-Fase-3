package com.czo.agendamento.adapter.in.security;

import com.czo.agendamento.adapter.out.persistence.repository.UsuarioJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UsuarioDetailsService implements UserDetailsService {

    private final UsuarioJpaRepository usuarios;

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String login) {
        return usuarios.findByLogin(login)
                .map(u -> new UsuarioAutenticado(u.getId(), u.getLogin(), u.getSenhaHash(), u.getPerfil()))
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado"));
    }
}
