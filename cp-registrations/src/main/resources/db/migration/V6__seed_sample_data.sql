-- ================================================================
-- V6: Seed de dados de exemplo
-- ================================================================

-- Banco do Brasil
INSERT INTO registrations.bancos (codigo_banco, nome, nome_reduzido, cnpj, layout_cnab_padrao)
VALUES ('001', 'Banco do Brasil S.A.', 'Banco do Brasil', '00.000.000/0001-91', 'CNAB240')
ON CONFLICT (codigo_banco) DO NOTHING;

-- Caixa Econômica Federal
INSERT INTO registrations.bancos (codigo_banco, nome, nome_reduzido, cnpj, layout_cnab_padrao)
VALUES ('104', 'Caixa Econômica Federal', 'Caixa', '00.000.000/0001-91', 'CNAB240')
ON CONFLICT (codigo_banco) DO NOTHING;

-- Bradesco
INSERT INTO registrations.bancos (codigo_banco, nome, nome_reduzido, cnpj, layout_cnab_padrao)
VALUES ('237', 'Banco Bradesco S.A.', 'Bradesco', '60.746.948/0001-12', 'CNAB400')
ON CONFLICT (codigo_banco) DO NOTHING;

-- Itaú
INSERT INTO registrations.bancos (codigo_banco, nome, nome_reduzido, cnpj, layout_cnab_padrao)
VALUES ('341', 'Itaú Unibanco S.A.', 'Itaú', '60.701.190/0001-04', 'CNAB400')
ON CONFLICT (codigo_banco) DO NOTHING;

-- Santander
INSERT INTO registrations.bancos (codigo_banco, nome, nome_reduzido, cnpj, layout_cnab_padrao)
VALUES ('033', 'Banco Santander (Brasil) S.A.', 'Santander', '90.400.888/0001-42', 'CNAB240')
ON CONFLICT (codigo_banco) DO NOTHING;

-- Sicoob
INSERT INTO registrations.bancos (codigo_banco, nome, nome_reduzido, cnpj, layout_cnab_padrao)
VALUES ('756', 'Banco Cooperativo do Brasil S.A.', 'Sicoob', '02.038.797/0001-67', 'CNAB400')
ON CONFLICT (codigo_banco) DO NOTHING;

-- Layouts para Banco do Brasil (CNAB240)
INSERT INTO registrations.bank_layouts (banco_id, layout, parametros)
SELECT id, 'CNAB240', '{"codigo_banco": "001", "versao_layout": "12.0"}'
FROM registrations.bancos WHERE codigo_banco = '001'
ON CONFLICT (banco_id, layout) DO NOTHING;

-- Layouts para Bradesco (CNAB400)
INSERT INTO registrations.bank_layouts (banco_id, layout, parametros)
SELECT id, 'CNAB400', '{"codigo_banco": "237", "versao_layout": "8.0"}'
FROM registrations.bancos WHERE codigo_banco = '237'
ON CONFLICT (banco_id, layout) DO NOTHING;
