CREATE TABLE usuarios (
    id          BIGSERIAL PRIMARY KEY,
    nome        VARCHAR(150) NOT NULL,
    email       VARCHAR(150) NOT NULL UNIQUE,
    login       VARCHAR(60)  NOT NULL UNIQUE,
    senha_hash  VARCHAR(100) NOT NULL,
    perfil      VARCHAR(20)  NOT NULL CHECK (perfil IN ('MEDICO', 'ENFERMEIRO', 'PACIENTE'))
);

CREATE TABLE consultas (
    id             BIGSERIAL PRIMARY KEY,
    paciente_id    BIGINT       NOT NULL REFERENCES usuarios (id),
    medico_id      BIGINT       NOT NULL REFERENCES usuarios (id),
    data_hora      TIMESTAMP    NOT NULL,
    motivo         VARCHAR(255),
    observacoes    TEXT,
    status         VARCHAR(20)  NOT NULL CHECK (status IN ('AGENDADA', 'REALIZADA', 'CANCELADA')),
    criado_em      TIMESTAMP    NOT NULL DEFAULT now(),
    atualizado_em  TIMESTAMP    NOT NULL DEFAULT now()
);

CREATE INDEX idx_consultas_paciente ON consultas (paciente_id);
CREATE INDEX idx_consultas_data_hora ON consultas (data_hora);
