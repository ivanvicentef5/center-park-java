-- V1: conta_corrente (ledger imutável)
CREATE TABLE IF NOT EXISTS manager.conta_corrente (
    id BIGSERIAL PRIMARY KEY, uuid UUID DEFAULT gen_random_uuid() UNIQUE, tenant_id BIGINT NOT NULL DEFAULT 1,
    cliente_id BIGINT NOT NULL, tipo VARCHAR(20) NOT NULL,
    valor NUMERIC(12,2) NOT NULL, saldo_anterior NUMERIC(12,2) NOT NULL, saldo_atual NUMERIC(12,2) NOT NULL,
    forma_pagamento VARCHAR(20), descricao TEXT, documento_referencia VARCHAR(100),
    data_movimento DATE NOT NULL DEFAULT CURRENT_DATE, created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);
CREATE INDEX idx_cc_cliente ON manager.conta_corrente(cliente_id);
CREATE INDEX idx_cc_data ON manager.conta_corrente(data_movimento);

-- V2: balances
CREATE TABLE IF NOT EXISTS manager.balances (
    id BIGSERIAL PRIMARY KEY, uuid UUID DEFAULT gen_random_uuid() UNIQUE, tenant_id BIGINT NOT NULL DEFAULT 1,
    cliente_id BIGINT NOT NULL UNIQUE,
    saldo NUMERIC(12,2) NOT NULL DEFAULT 0, total_receber NUMERIC(12,2) NOT NULL DEFAULT 0,
    total_pago NUMERIC(12,2) NOT NULL DEFAULT 0, ultima_atualizacao TIMESTAMPTZ,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(), updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);
CREATE INDEX idx_balances_cliente ON manager.balances(cliente_id);
