package com.czo.notificacao.application.port.in;

public interface ProcessarEventoConsultaUseCase {
    void executar(ProcessarEventoConsultaCommand comando);
}
