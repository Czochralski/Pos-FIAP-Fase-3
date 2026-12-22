package com.czo.notificacao.adapter.out.persistence;

import com.czo.notificacao.adapter.out.persistence.entities.JpaLembreteEntity;
import com.czo.notificacao.domain.model.Consulta;
import com.czo.notificacao.domain.model.Lembrete;
import org.springframework.stereotype.Component;

@Component
class PersistenceMapper {

    Lembrete toDomain(JpaLembreteEntity entity) {
        Consulta consulta = new Consulta(
                entity.getConsultaId(),
                entity.getPacienteNome(),
                entity.getPacienteEmail(),
                entity.getMedicoNome(),
                entity.getDataConsulta());
        return Lembrete.restaurar(
                entity.getId(),
                consulta,
                entity.getEnviarEm(),
                entity.getStatus(),
                entity.getTentativas());
    }

    JpaLembreteEntity toEntity(Lembrete lembrete) {
        Consulta consulta = lembrete.getConsulta();
        JpaLembreteEntity entity = new JpaLembreteEntity();
        entity.setId(lembrete.getId());
        entity.setConsultaId(consulta.id());
        entity.setPacienteNome(consulta.pacienteNome());
        entity.setPacienteEmail(consulta.pacienteEmail());
        entity.setMedicoNome(consulta.medicoNome());
        entity.setDataConsulta(consulta.dataHora());
        entity.setEnviarEm(lembrete.getEnviarEm());
        entity.setStatus(lembrete.getStatus());
        entity.setTentativas(lembrete.getTentativas());
        return entity;
    }
}
