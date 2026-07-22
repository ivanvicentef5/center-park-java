-- ================================================================
-- V4: Criar tabela de Layouts por Banco
-- ================================================================
CREATE TABLE IF NOT EXISTS registrations.bank_layouts (
    id BIGSERIAL PRIMARY KEY,
    banco_id BIGINT NOT NULL REFERENCES registrations.bancos(id) ON DELETE CASCADE,
    layout VARCHAR(20) NOT NULL,
    parametros JSONB,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
    CONSTRAINT uq_bank_layout UNIQUE (banco_id, layout)
);

CREATE INDEX IF NOT EXISTS idx_bank_layouts_banco_id ON registrations.bank_layouts(banco_id);
