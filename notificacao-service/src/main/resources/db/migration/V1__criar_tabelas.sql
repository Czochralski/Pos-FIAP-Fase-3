CREATE TABLE lembretes (
    id              BIGSERIAL PRIMARY KEY,
    consulta_id     BIGINT       NOT NULL UNIQUE,
    paciente_nome   VARCHAR(150) NOT NULL,
    paciente_email  VARCHAR(150) NOT NULL,
    medico_nome     VARCHAR(150) NOT NULL,
    data_consulta   TIMESTAMP    NOT NULL,
    enviar_em       TIMESTAMP    NOT NULL,
    status          VARCHAR(20)  NOT NULL CHECK (status IN ('PENDENTE', 'ENVIADO')),
    tentativas      INT          NOT NULL DEFAULT 0
);

CREATE INDEX idx_lembretes_pendentes ON lembretes (status, enviar_em);

CREATE TABLE eventos_processados (
    event_id        UUID         PRIMARY KEY,
    processado_em   TIMESTAMP    NOT NULL DEFAULT now()
);
