-- ================================================================
-- V2: Seed de dados de exemplo
-- ================================================================
INSERT INTO receivable.contas_receber (cliente_id, competencia, valor_total, data_vencimento, status)
VALUES
    (1, '2026-07', 250.00, '2026-07-10', 'PENDENTE'),
    (1, '2026-08', 250.00, '2026-08-10', 'PENDENTE'),
    (2, '2026-07', 350.00, '2026-07-05', 'PAGO'),
    (3, '2026-06', 180.00, '2026-06-15', 'ATRASADO'),
    (3, '2026-07', 180.00, '2026-07-15', 'PENDENTE')
ON CONFLICT DO NOTHING;

-- Atualizar a conta paga
UPDATE receivable.contas_receber
SET valor_pago = 350.00, data_pagamento = '2026-07-04', forma_pagamento = 'PIX'
WHERE cliente_id = 2 AND competencia = '2026-07';
