package com.czo.agendamento.domain.model;

import com.czo.agendamento.domain.exception.RegraDeNegocioException;
import java.time.LocalDateTime;
import java.util.Objects;

public class Consulta {

    private static final int MOTIVO_TAMANHO_MAXIMO = 255;

    private final Long id;
    private final Usuario paciente;
    private final Usuario medico;
    private LocalDateTime dataHora;
    private String motivo;
    private String observacoes;
    private StatusConsulta status;
    private final LocalDateTime criadoEm;
    private LocalDateTime atualizadoEm;

    private Consulta(Long id, Usuario paciente, Usuario medico, LocalDateTime dataHora, String motivo,
                     String observacoes, StatusConsulta status, LocalDateTime criadoEm, LocalDateTime atualizadoEm) {
        this.id = id;
        this.paciente = paciente;
        this.medico = medico;
        this.dataHora = dataHora;
        this.motivo = motivo;
        this.observacoes = observacoes;
        this.status = status;
        this.criadoEm = criadoEm;
        this.atualizadoEm = atualizadoEm;
    }

    public static Consulta agendar(Usuario paciente, Usuario medico, LocalDateTime dataHora,
                                   String motivo, LocalDateTime agora) {
        exigirPerfil(paciente, Perfil.PACIENTE, "O paciente informado não tem perfil de paciente");
        exigirPerfil(medico, Perfil.MEDICO, "O médico informado não tem perfil de médico");
        exigirDataFutura(dataHora, agora);
        validarMotivo(motivo);
        return new Consulta(null, paciente, medico, dataHora, motivo, null,
                StatusConsulta.AGENDADA, agora, agora);
    }

    public static Consulta restaurar(Long id, Usuario paciente, Usuario medico, LocalDateTime dataHora,
                                     String motivo, String observacoes, StatusConsulta status,
                                     LocalDateTime criadoEm, LocalDateTime atualizadoEm) {
        return new Consulta(id, paciente, medico, dataHora, motivo, observacoes, status, criadoEm, atualizadoEm);
    }

    public void editar(LocalDateTime novaDataHora, String novoMotivo, String novasObservacoes, LocalDateTime agora) {
        exigirAgendada("editar");
        if (!Objects.equals(novaDataHora, this.dataHora)) {
            exigirDataFutura(novaDataHora, agora);
        }
        validarMotivo(novoMotivo);
        this.dataHora = novaDataHora;
        this.motivo = novoMotivo;
        this.observacoes = novasObservacoes;
        this.atualizadoEm = agora;
    }

    public void cancelar(LocalDateTime agora) {
        exigirAgendada("cancelar");
        this.status = StatusConsulta.CANCELADA;
        this.atualizadoEm = agora;
    }

    public boolean pertenceAoPaciente(Long pacienteId) {
        return paciente.id().equals(pacienteId);
    }

    public boolean podeSerVisualizadaPor(Long usuarioId, Perfil perfil) {
        return perfil != Perfil.PACIENTE || pertenceAoPaciente(usuarioId);
    }

    private void exigirAgendada(String acao) {
        if (status != StatusConsulta.AGENDADA) {
            throw new RegraDeNegocioException(
                    "Não é possível " + acao + " uma consulta com status " + status);
        }
    }

    private static void exigirPerfil(Usuario usuario, Perfil perfil, String mensagem) {
        if (usuario == null || !usuario.temPerfil(perfil)) {
            throw new RegraDeNegocioException(mensagem);
        }
    }

    private static void exigirDataFutura(LocalDateTime dataHora, LocalDateTime agora) {
        if (dataHora == null || !dataHora.isAfter(agora)) {
            throw new RegraDeNegocioException("A data da consulta precisa estar no futuro");
        }
    }

    private static void validarMotivo(String motivo) {
        if (motivo != null && motivo.length() > MOTIVO_TAMANHO_MAXIMO) {
            throw new RegraDeNegocioException("O motivo pode ter no máximo " + MOTIVO_TAMANHO_MAXIMO + " caracteres");
        }
    }

    public Long getId() {
        return id;
    }

    public Usuario getPaciente() {
        return paciente;
    }

    public Usuario getMedico() {
        return medico;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public String getMotivo() {
        return motivo;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public StatusConsulta getStatus() {
        return status;
    }

    public LocalDateTime getCriadoEm() {
        return criadoEm;
    }

    public LocalDateTime getAtualizadoEm() {
        return atualizadoEm;
    }
}
