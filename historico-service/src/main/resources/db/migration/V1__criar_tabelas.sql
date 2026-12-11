CREATE TABLE historico_consultas (
    consulta_id     BIGINT       PRIMARY KEY,
    paciente_id     BIGINT       NOT NULL,
    paciente_nome   VARCHAR(150) NOT NULL,
    medico_id       BIGINT       NOT NULL,
    medico_nome     VARCHAR(150) NOT NULL,
    data_hora       TIMESTAMP    NOT NULL,
    motivo          VARCHAR(255),
    observacoes     TEXT,
    status          VARCHAR(20)  NOT NULL,
    atualizado_em   TIMESTAMP    NOT NULL
);

CREATE INDEX idx_historico_paciente_data ON historico_consultas (paciente_id, data_hora);

-- Idempotência: um evento já processado é ignorado se chegar de novo.
CREATE TABLE eventos_processados (
    event_id        UUID         PRIMARY KEY,
    processado_em   TIMESTAMP    NOT NULL DEFAULT now()
);
