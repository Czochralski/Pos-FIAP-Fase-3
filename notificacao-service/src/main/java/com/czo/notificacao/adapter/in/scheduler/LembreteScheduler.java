package com.czo.notificacao.adapter.in.scheduler;

import com.czo.notificacao.application.port.in.EnviarLembretesUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Component
@RequiredArgsConstructor
public class LembreteScheduler {

    private final EnviarLembretesUseCase enviarLembretes;

    @Transactional
    @Scheduled(fixedDelayString = "${notificacao.intervalo}")
    public void enviarPendentes() {
        int enviados = enviarLembretes.executar();
        if (enviados > 0) {
            log.info("{} lembrete(s) enviado(s)", enviados);
        }
    }
}
