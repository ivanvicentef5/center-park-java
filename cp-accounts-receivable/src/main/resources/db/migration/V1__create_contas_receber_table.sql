-- ================================================================
-- V1: Criar tabela de contas a receber (mensalidades)
-- ================================================================
CREATE TABLE IF NOT EXISTS receivable.contas_receber (
    id BIGSERIAL PRIMARY KEY,
    uuid UUID NOT NULL DEFAULT gen_random_uuid() UNIQUE,
    tenant_id BIGINT NOT NULL DEFAULT 1,
    cliente_id BIGINT NOT NULL,
    competencia VARCHAR(7) NOT NULL,
    valor_total NUMERIC(12,2) NOT NULL,
    valor_pago NUMERIC(12,2) DEFAULT 0,
    data_vencimento DATE NOT NULL,
    data_pagamento DATE,
    status VARCHAR(20) NOT NULL DEFAULT 'PENDENTE',
    forma_pagamento VARCHAR(20),
    observacoes TEXT,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
    deleted_at TIMESTAMP WITH TIME ZONE
);

CREATE INDEX IF NOT EXISTS idx_contas_receber_tenant ON receivable.contas_receber(tenant_id);
CREATE INDEX IF NOT EXISTS idx_contas_receber_cliente ON receivable.contas_receber(cliente_id);
CREATE INDEX IF NOT EXISTS idx_contas_receber_status ON receivable.contas_receber(status);
CREATE INDEX IF NOT EXISTS idx_contas_receber_competencia ON receivable.contas_receber(competencia);
