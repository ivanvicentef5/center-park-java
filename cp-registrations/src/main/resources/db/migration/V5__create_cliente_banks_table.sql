-- ================================================================
-- V5: Tabela associativa N:N entre Clientes e Bancos
-- ================================================================
CREATE TABLE IF NOT EXISTS registrations.cliente_banks (
    cliente_id BIGINT NOT NULL REFERENCES registrations.clientes(id) ON DELETE CASCADE,
    banco_id BIGINT NOT NULL REFERENCES registrations.bancos(id) ON DELETE CASCADE,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
    PRIMARY KEY (cliente_id, banco_id)
);

CREATE INDEX IF NOT EXISTS idx_cliente_banks_banco_id ON registrations.cliente_banks(banco_id);
