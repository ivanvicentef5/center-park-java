-- V1: contas_pagar
CREATE TABLE IF NOT EXISTS payable.contas_pagar (
    id BIGSERIAL PRIMARY KEY, uuid UUID DEFAULT gen_random_uuid() UNIQUE, tenant_id BIGINT DEFAULT 1,
    fornecedor VARCHAR(255) NOT NULL, descricao TEXT, categoria VARCHAR(100),
    valor_total NUMERIC(12,2) NOT NULL, valor_pago NUMERIC(12,2) DEFAULT 0,
    data_vencimento DATE NOT NULL, data_pagamento DATE,
    status VARCHAR(20) DEFAULT 'PENDENTE', forma_pagamento VARCHAR(20), observacoes TEXT,
    is_active BOOLEAN DEFAULT TRUE, created_at TIMESTAMPTZ DEFAULT NOW(), updated_at TIMESTAMPTZ DEFAULT NOW(), deleted_at TIMESTAMPTZ
);
CREATE INDEX idx_contas_pagar_status ON payable.contas_pagar(status);
CREATE INDEX idx_contas_pagar_fornecedor ON payable.contas_pagar(fornecedor);
