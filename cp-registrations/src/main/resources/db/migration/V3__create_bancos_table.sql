-- ================================================================
-- V3: Criar tabela de Bancos (Instituições Financeiras)
-- ================================================================
CREATE TABLE IF NOT EXISTS registrations.bancos (
    id BIGSERIAL PRIMARY KEY,
    uuid UUID NOT NULL DEFAULT gen_random_uuid() UNIQUE,
    codigo_banco VARCHAR(10) NOT NULL UNIQUE,
    nome VARCHAR(255) NOT NULL,
    nome_reduzido VARCHAR(100),
    cnpj VARCHAR(20),
    website VARCHAR(255),
    layout_cnab_padrao VARCHAR(20),
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW()
);

CREATE INDEX IF NOT EXISTS idx_bancos_codigo ON registrations.bancos(codigo_banco);
CREATE INDEX IF NOT EXISTS idx_bancos_nome ON registrations.bancos(nome);
