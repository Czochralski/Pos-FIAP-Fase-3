CREATE TABLE outbox_eventos (
    id            BIGSERIAL PRIMARY KEY,
    event_id      UUID         NOT NULL UNIQUE,
    routing_key   VARCHAR(100) NOT NULL,
    payload       TEXT         NOT NULL,
    criado_em     TIMESTAMP    NOT NULL,
    publicado_em  TIMESTAMP
);

CREATE INDEX idx_outbox_pendentes ON outbox_eventos (id) WHERE publicado_em IS NULL;
