-- ================================================================
-- V2: Criar tabela de Clientes
-- ================================================================
CREATE TABLE IF NOT EXISTS registrations.clientes (
    id BIGSERIAL PRIMARY KEY,
    uuid UUID NOT NULL DEFAULT gen_random_uuid() UNIQUE,
    tenant_id BIGINT NOT NULL REFERENCES registrations.tenants(id),
    nome VARCHAR(255) NOT NULL,
    cpf_cnpj VARCHAR(20) NOT NULL,
    email VARCHAR(255),
    telefone VARCHAR(20),
    placa_veiculo VARCHAR(20),
    veiculo_descricao VARCHAR(255),
    endereco TEXT,
    vencimento_dia INTEGER NOT NULL DEFAULT 5,
    observacoes TEXT,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
    deleted_at TIMESTAMP WITH TIME ZONE,
    CONSTRAINT uq_clientes_cpf_cnpj UNIQUE (tenant_id, cpf_cnpj)
);

CREATE INDEX IF NOT EXISTS idx_clientes_tenant_id ON registrations.clientes(tenant_id);
CREATE INDEX IF NOT EXISTS idx_clientes_nome ON registrations.clientes(nome);
CREATE INDEX IF NOT EXISTS idx_clientes_is_active ON registrations.clientes(is_active);
