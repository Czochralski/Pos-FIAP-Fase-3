package com.czo.notificacao.config;

import com.czo.notificacao.application.port.in.EnviarLembretesUseCase;
import com.czo.notificacao.application.port.in.ProcessarEventoConsultaUseCase;
import com.czo.notificacao.application.port.out.EventoProcessadoRepositoryPort;
import com.czo.notificacao.application.port.out.LembreteRepositoryPort;
import com.czo.notificacao.application.port.out.NotificadorPort;
import com.czo.notificacao.application.service.EnviarLembretesService;
import com.czo.notificacao.application.service.ProcessarEventoConsultaService;
import java.time.Clock;
import java.time.ZoneId;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfig {

    @Bean
    Clock clock() {
        return Clock.system(ZoneId.of("America/Sao_Paulo"));
    }

    @Bean
    ProcessarEventoConsultaUseCase processarEventoConsultaUseCase(EventoProcessadoRepositoryPort eventos,
                                                                  LembreteRepositoryPort lembretes,
                                                                  NotificadorPort notificador,
                                                                  NotificacaoProperties props, Clock clock) {
        return new ProcessarEventoConsultaService(eventos, lembretes, notificador, props.antecedencia(), clock);
    }

    @Bean
    EnviarLembretesUseCase enviarLembretesUseCase(LembreteRepositoryPort lembretes, NotificadorPort notificador, Clock clock) {
        return new EnviarLembretesService(lembretes, notificador, clock);
    }
}
