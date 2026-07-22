-- Tabela de arquivos CNAB
CREATE TABLE IF NOT EXISTS cnab.cnab_files (
    id BIGSERIAL PRIMARY KEY, uuid UUID DEFAULT gen_random_uuid() UNIQUE, tenant_id BIGINT DEFAULT 1,
    bank_id BIGINT NOT NULL, tipo VARCHAR(20) NOT NULL, layout VARCHAR(20) NOT NULL,
    filename VARCHAR(255) NOT NULL, original_filename VARCHAR(255), file_size BIGINT,
    status VARCHAR(20) DEFAULT 'PENDENTE', total_registros INTEGER, total_erros INTEGER,
    log_processamento TEXT, created_at TIMESTAMPTZ DEFAULT NOW(), processed_at TIMESTAMPTZ
);
CREATE INDEX idx_cnab_status ON cnab.cnab_files(status);
CREATE INDEX idx_cnab_created ON cnab.cnab_files(created_at);
