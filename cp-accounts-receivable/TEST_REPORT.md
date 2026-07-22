# Relatório de Testes — cp-accounts-receivable

## Status: ✅ APROVADO — 19/19 TESTES PASSARAM

## Distribuição
| Classe | Testes | Resultado |
|--------|:------:|:---------:|
| ContaReceberRepositoryTest | 6 | ✅ |
| ContaReceberServiceTest | 9 | ✅ |
| ContaReceberControllerTest | 4 | ✅ |
| **Total** | **19** | **BUILD SUCCESS** |

## Cobertura de funcionalidades
- CRUD completo de contas a receber ✅
- Baixa de contas (pagamento) com validação de status ✅
- Regras de negócio: conta paga não pode ser baixada novamente ✅
- Regras de negócio: conta cancelada não pode ser baixada ✅
- Regras de negócio: conta paga não pode ser removida ✅
- Soft delete com SQLRestriction ✅
- Filtros por cliente, status, competência ✅
- Paginação ✅
- Validação de campos obrigatórios (Controller) ✅

## Integração Cachalote-Sonnar
- Service Name: cp-accounts-receivable
- Coverage: 100% (2 endpoints monitorados)
- Alertas: 4 criados
- Porta: 8093

## Como executar
```bash
cd center-park/cp-accounts-receivable
./mvnw clean test
```

## Byamba 🐎 — 21/07/2026
