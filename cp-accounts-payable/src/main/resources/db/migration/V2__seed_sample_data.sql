INSERT INTO payable.contas_pagar (fornecedor, descricao, categoria, valor_total, data_vencimento, status) VALUES
('Energisa S.A.', 'Conta de energia julho/2026', 'UTILIDADES', 850.00, '2026-07-15', 'PENDENTE'),
('Águas do Rio', 'Conta de água julho/2026', 'UTILIDADES', 320.00, '2026-07-20', 'PENDENTE'),
('Prosegur', 'Monitoramento mensal julho/2026', 'SEGURANCA', 1200.00, '2026-07-10', 'PAGO')
ON CONFLICT DO NOTHING;
UPDATE payable.contas_pagar SET valor_pago=1200.00, data_pagamento='2026-07-09', forma_pagamento='TRANSFERENCIA' WHERE fornecedor='Prosegur';
