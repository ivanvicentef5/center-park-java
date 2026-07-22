-- ================================================================
-- V1: Criar tabela de Tenants (referência para relacionamentos)
-- ================================================================
CREATE TABLE IF NOT EXISTS registrations.tenants (
    id BIGSERIAL PRIMARY KEY,
    uuid UUID NOT NULL DEFAULT gen_random_uuid() UNIQUE,
    nome VARCHAR(255) NOT NULL,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW()
);

-- Tenant padrão para o sistema
INSERT INTO registrations.tenants (uuid, nome) VALUES
    (gen_random_uuid(), 'Center-Park Administradora')
ON CONFLICT DO NOTHING;
