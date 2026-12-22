package com.czo.notificacao.domain.model;

import java.time.Duration;
import java.time.LocalDateTime;

public class Lembrete {

    private final Long id;
    private Consulta consulta;
    private LocalDateTime enviarEm;
    private StatusLembrete status;
    private int tentativas;

    private Lembrete(Long id, Consulta consulta, LocalDateTime enviarEm, StatusLembrete status, int tentativas) {
        this.id = id;
        this.consulta = consulta;
        this.enviarEm = enviarEm;
        this.status = status;
        this.tentativas = tentativas;
    }

    public static Lembrete programar(Consulta consulta, Duration antecedencia) {
        return new Lembrete(null, consulta, consulta.dataHora().minus(antecedencia), StatusLembrete.PENDENTE, 0);
    }

    public static Lembrete restaurar(Long id, Consulta consulta, LocalDateTime enviarEm,
                                     StatusLembrete status, int tentativas) {
        return new Lembrete(id, consulta, enviarEm, status, tentativas);
    }

    public void atualizar(Consulta novaConsulta, Duration antecedencia) {
        boolean dataMudou = !consulta.dataHora().equals(novaConsulta.dataHora());
        this.consulta = novaConsulta;
        if (dataMudou) {
            this.enviarEm = novaConsulta.dataHora().minus(antecedencia);
            this.status = StatusLembrete.PENDENTE;
            this.tentativas = 0;
        }
    }

    public void cancelar() {
        this.status = StatusLembrete.CANCELADO;
    }

    public void expirar() {
        this.status = StatusLembrete.EXPIRADO;
    }

    public void registrarEnvio() {
        this.tentativas++;
        this.status = StatusLembrete.ENVIADO;
    }

    public void registrarFalha() {
        this.tentativas++;
    }

    public boolean estaCancelado() {
        return status == StatusLembrete.CANCELADO;
    }

    public Long getId() {
        return id;
    }

    public Consulta getConsulta() {
        return consulta;
    }

    public LocalDateTime getEnviarEm() {
        return enviarEm;
    }

    public StatusLembrete getStatus() {
        return status;
    }

    public int getTentativas() {
        return tentativas;
    }
}
