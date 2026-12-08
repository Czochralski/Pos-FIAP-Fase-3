package com.czo.agendamento.domain.model;

public record Usuario(Long id, String nome, String email, Perfil perfil) {

    public boolean temPerfil(Perfil esperado) {
        return perfil == esperado;
    }
}
