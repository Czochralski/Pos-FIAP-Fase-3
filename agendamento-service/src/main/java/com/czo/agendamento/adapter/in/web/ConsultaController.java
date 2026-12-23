package com.czo.agendamento.adapter.in.web;

import com.czo.agendamento.application.port.in.BuscarConsultaUseCase;
import com.czo.agendamento.application.port.in.CancelarConsultaUseCase;
import com.czo.agendamento.application.port.in.CriarConsultaUseCase;
import com.czo.agendamento.application.port.in.EditarConsultaUseCase;
import com.czo.agendamento.application.port.in.Solicitante;
import com.czo.agendamento.adapter.in.security.JwtTokenService;
import com.czo.agendamento.domain.model.Consulta;
import com.czo.agendamento.domain.model.Perfil;
import com.czo.agendamento.adapter.in.web.dto.ConsultaResponseDTO;
import com.czo.agendamento.adapter.in.web.dto.CriarConsultaRequestDTO;
import com.czo.agendamento.adapter.in.web.dto.EditarConsultaRequestDTO;
import jakarta.validation.Valid;
import java.net.URI;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/consultas")
@RequiredArgsConstructor
public class ConsultaController {

    private final CriarConsultaUseCase criarConsulta;
    private final EditarConsultaUseCase editarConsulta;
    private final CancelarConsultaUseCase cancelarConsulta;
    private final BuscarConsultaUseCase buscarConsulta;

    @Transactional
    @PostMapping
    @PreAuthorize("hasAnyRole('MEDICO', 'ENFERMEIRO')")
    public ResponseEntity<ConsultaResponseDTO> criar(@RequestBody @Valid CriarConsultaRequestDTO request,
                                                  UriComponentsBuilder uriBuilder) {
        Consulta consulta = criarConsulta.executar(request.toCommand());
        URI location = uriBuilder.path("/consultas/{id}").buildAndExpand(consulta.getId()).toUri();
        return ResponseEntity.created(location).body(ConsultaResponseDTO.de(consulta));
    }

    @Transactional
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('MEDICO', 'ENFERMEIRO')")
    public ConsultaResponseDTO editar(@PathVariable Long id, @RequestBody @Valid EditarConsultaRequestDTO request) {
        return ConsultaResponseDTO.de(editarConsulta.executar(id, request.toCommand()));
    }

    @Transactional
    @PatchMapping("/{id}/cancelamento")
    @PreAuthorize("hasAnyRole('MEDICO')")
    public ConsultaResponseDTO cancelar(@PathVariable Long id) {
        return ConsultaResponseDTO.de(cancelarConsulta.executar(id));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('MEDICO', 'ENFERMEIRO', 'PACIENTE')")
    public ConsultaResponseDTO buscar(@PathVariable Long id, @AuthenticationPrincipal Jwt jwt) {
        return ConsultaResponseDTO.de(buscarConsulta.executar(id, solicitante(jwt)));
    }

    private Solicitante solicitante(Jwt jwt) {
        Number usuarioId = jwt.getClaim(JwtTokenService.CLAIM_USUARIO_ID);
        Perfil perfil = Perfil.valueOf(jwt.getClaimAsStringList(JwtTokenService.CLAIM_ROLES).getFirst());
        return new Solicitante(usuarioId.longValue(), perfil);
    }
}
