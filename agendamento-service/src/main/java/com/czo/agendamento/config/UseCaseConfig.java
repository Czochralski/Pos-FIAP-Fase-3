package com.czo.agendamento.config;

import com.czo.agendamento.application.port.in.BuscarConsultaUseCase;
import com.czo.agendamento.application.port.in.CancelarConsultaUseCase;
import com.czo.agendamento.application.port.in.CriarConsultaUseCase;
import com.czo.agendamento.application.port.in.EditarConsultaUseCase;
import com.czo.agendamento.application.port.out.ConsultaEventPublisherPort;
import com.czo.agendamento.application.port.out.ConsultaRepositoryPort;
import com.czo.agendamento.application.port.out.UsuarioRepositoryPort;
import com.czo.agendamento.application.service.BuscarConsultaService;
import com.czo.agendamento.application.service.CancelarConsultaService;
import com.czo.agendamento.application.service.CriarConsultaService;
import com.czo.agendamento.application.service.EditarConsultaService;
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
    CriarConsultaUseCase criarConsultaUseCase(ConsultaRepositoryPort consultas, UsuarioRepositoryPort usuarios,
                                              ConsultaEventPublisherPort eventos, Clock clock) {
        return new CriarConsultaService(consultas, usuarios, eventos, clock);
    }

    @Bean
    EditarConsultaUseCase editarConsultaUseCase(ConsultaRepositoryPort consultas, ConsultaEventPublisherPort eventos, Clock clock) {
        return new EditarConsultaService(consultas, eventos, clock);
    }

    @Bean
    CancelarConsultaUseCase cancelarConsultaUseCase(ConsultaRepositoryPort consultas, ConsultaEventPublisherPort eventos, Clock clock) {
        return new CancelarConsultaService(consultas, eventos, clock);
    }

    @Bean
    BuscarConsultaUseCase buscarConsultaUseCase(ConsultaRepositoryPort consultas) {
        return new BuscarConsultaService(consultas);
    }
}
