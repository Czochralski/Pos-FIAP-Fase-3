package com.czo.agendamento.adapter.out.persistence;

import com.czo.agendamento.adapter.out.persistence.repository.ConsultaJpaRepository;
import com.czo.agendamento.application.port.out.ConsultaRepositoryPort;
import com.czo.agendamento.domain.exception.RecursoNaoEncontradoException;
import com.czo.agendamento.domain.model.Consulta;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class ConsultaPersistenceAdapter implements ConsultaRepositoryPort {

    private final ConsultaJpaRepository consultas;
    private final PersistenceMapper mapper;

    @Override
    @Transactional
    public Consulta salvar(Consulta consulta) {
        if (consulta.getId() != null && !consultas.existsById(consulta.getId())) {
            throw new RecursoNaoEncontradoException("Consulta " + consulta.getId() + " não encontrada");
        }

        return mapper.toDomain(consultas.save(mapper.toEntity(consulta)));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Consulta> buscarPorId(Long id) {
        return consultas.findById(id).map(mapper::toDomain);
    }
}
