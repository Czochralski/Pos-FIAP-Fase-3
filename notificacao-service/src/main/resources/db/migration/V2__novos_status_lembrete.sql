ALTER TABLE lembretes DROP CONSTRAINT lembretes_status_check;

ALTER TABLE lembretes ADD CONSTRAINT lembretes_status_check
    CHECK (status IN ('PENDENTE', 'ENVIADO', 'CANCELADO', 'EXPIRADO'));
