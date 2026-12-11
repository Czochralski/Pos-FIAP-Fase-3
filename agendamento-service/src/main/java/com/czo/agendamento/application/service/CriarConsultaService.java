package com.czo.agendamento.application.service;

import com.czo.agendamento.application.port.in.CriarConsultaCommand;
import com.czo.agendamento.application.port.in.CriarConsultaUseCase;
import com.czo.agendamento.application.port.out.ConsultaEventPublisherPort;
import com.czo.agendamento.application.port.out.ConsultaRepositoryPort;
import com.czo.agendamento.application.port.out.UsuarioRepositoryPort;
import com.czo.agendamento.domain.exception.RecursoNaoEncontradoException;
import com.czo.agendamento.domain.model.Consulta;
import com.czo.agendamento.domain.model.Usuario;
import java.time.Clock;
import java.time.LocalDateTime;

public class CriarConsultaService implements CriarConsultaUseCase {

    private final ConsultaRepositoryPort consultas;
    private final UsuarioRepositoryPort usuarios;
    private final ConsultaEventPublisherPort eventos;
    private final Clock clock;

    public CriarConsultaService(ConsultaRepositoryPort consultas, UsuarioRepositoryPort usuarios, ConsultaEventPublisherPort eventos, Clock clock) {
        this.consultas = consultas;
        this.usuarios = usuarios;
        this.eventos = eventos;
        this.clock = clock;
    }

    @Override
    public Consulta executar(CriarConsultaCommand comando) {
        Usuario paciente = buscarUsuario(comando.pacienteId(), "Paciente");
        Usuario medico = buscarUsuario(comando.medicoId(), "Médico");

        Consulta consulta = Consulta.agendar(paciente, medico, comando.dataHora(),
                comando.motivo(), LocalDateTime.now(clock));

        Consulta salva = consultas.salvar(consulta);
        eventos.consultaCriada(salva);
        return salva;
    }

    private Usuario buscarUsuario(Long id, String papel) {
        return usuarios.buscarPorId(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException(papel + " " + id + " não encontrado"));
    }
}
