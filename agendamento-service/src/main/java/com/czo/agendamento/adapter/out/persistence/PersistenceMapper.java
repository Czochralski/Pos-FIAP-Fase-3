package com.czo.agendamento.adapter.out.persistence;

import com.czo.agendamento.adapter.out.persistence.entities.JpaConsultaEntity;
import com.czo.agendamento.adapter.out.persistence.entities.JpaUsuarioEntity;
import com.czo.agendamento.adapter.out.persistence.repository.UsuarioJpaRepository;
import com.czo.agendamento.domain.model.Consulta;
import com.czo.agendamento.domain.model.Usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
class PersistenceMapper {

    private final UsuarioJpaRepository usuarios;

    Usuario toDomain(JpaUsuarioEntity entity) {
        return new Usuario(entity.getId(), entity.getNome(), entity.getEmail(), entity.getPerfil());
    }

    Consulta toDomain(JpaConsultaEntity entity) {
        return Consulta.restaurar(
                entity.getId(),
                toDomain(entity.getPaciente()),
                toDomain(entity.getMedico()),
                entity.getDataHora(),
                entity.getMotivo(),
                entity.getObservacoes(),
                entity.getStatus(),
                entity.getCriadoEm(),
                entity.getAtualizadoEm());
    }

    JpaConsultaEntity toEntity(Consulta consulta) {
        JpaConsultaEntity entity = new JpaConsultaEntity();
        entity.setId(consulta.getId());
        entity.setPaciente(usuarios.getReferenceById(consulta.getPaciente().id()));
        entity.setMedico(usuarios.getReferenceById(consulta.getMedico().id()));
        entity.setDataHora(consulta.getDataHora());
        entity.setMotivo(consulta.getMotivo());
        entity.setObservacoes(consulta.getObservacoes());
        entity.setStatus(consulta.getStatus());
        entity.setCriadoEm(consulta.getCriadoEm());
        entity.setAtualizadoEm(consulta.getAtualizadoEm());
        return entity;
    }
}
