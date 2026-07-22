-- Seed: balance para clientes existentes
INSERT INTO manager.balances (cliente_id, saldo, total_receber, total_pago) VALUES
    (1, -250.00, 250.00, 0.00), (2, 350.00, 0.00, 350.00), (3, -180.00, 180.00, 0.00)
ON CONFLICT (cliente_id) DO NOTHING;

-- Ledger: lançamentos iniciais
INSERT INTO manager.conta_corrente (cliente_id, tipo, valor, saldo_anterior, saldo_atual, forma_pagamento, descricao, data_movimento) VALUES
    (2, 'RECEBER', 350.00, 0.00, 350.00, 'PIX', 'Pagamento mensalidade julho/2026', '2026-07-04'),
    (1, 'RECEBER', 250.00, 0.00, -250.00, NULL, 'Mensalidade julho/2026 em aberto', '2026-07-10')
ON CONFLICT DO NOTHING;
