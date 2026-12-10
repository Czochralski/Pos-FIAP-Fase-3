package com.czo.agendamento.adapter.in.security;

import com.czo.agendamento.config.JwtProperties;
import java.time.Clock;
import java.time.Instant;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class JwtTokenService {

    public static final String CLAIM_USUARIO_ID = "usuarioId";
    public static final String CLAIM_ROLES = "roles";

    private final JwtEncoder encoder;
    private final JwtProperties props;
    private final Clock clock;

    public TokenGerado gerar(UsuarioAutenticado usuario) {
        Instant agora = clock.instant();
        Instant expiraEm = agora.plus(props.expiracao());
        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer("agendamento-service")
                .subject(usuario.login())
                .issuedAt(agora)
                .expiresAt(expiraEm)
                .claim(CLAIM_USUARIO_ID, usuario.id())
                .claim(CLAIM_ROLES, List.of(usuario.perfil().name()))
                .build();
        JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();
        String token = encoder.encode(JwtEncoderParameters.from(header, claims)).getTokenValue();
        return new TokenGerado(token, expiraEm);
    }

    public record TokenGerado(String valor, Instant expiraEm) {
    }
}
