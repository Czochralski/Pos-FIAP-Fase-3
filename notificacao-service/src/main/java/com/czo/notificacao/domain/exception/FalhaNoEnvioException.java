package com.czo.notificacao.domain.exception;

public class FalhaNoEnvioException extends RuntimeException {

    public FalhaNoEnvioException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
