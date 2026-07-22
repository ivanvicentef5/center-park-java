# Center-Park Java 🏗️

Sistema de Gestão de Estacionamentos — Microserviços Java Spring Boot.

## Stack
- Java 17 + Spring Boot 3.3.1
- PostgreSQL + Flyway
- Docker Compose
- Kubernetes + ArgoCD
- Cachalote-Sonnar APM

## Microserviços

| MS | Porta | Descrição | Status |
|----|:-----:|-----------|:------:|
| cp-auth-login | 8087 | Autenticação JWT | ✅ |
| cp-registrations | 8082 | Cadastro de Clientes/Bancos | ✅ |
| cp-accounts-receivable | 8093 | Contas a Receber | ✅ |
| cp-accounts-payable | 8084 | Contas a Pagar | ✅ |
| cp-manager | 8085 | Dashboard, Ledger, Balance | ✅ |
| cp-cnab | 8086 | Processamento CNAB | ✅ |

## Deploy Local
```bash
docker compose --profile all up -d
```

## Integração APM
Cada MS envia métricas para o [Cachalote-Sonnar](http://191.252.182.109:8090).
Consulte `CACHALOTE_INTEGRATION.md` para detalhes.

ShowRRasco! 🛹🔥
