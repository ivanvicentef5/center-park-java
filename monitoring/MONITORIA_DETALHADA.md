# 📊 MONITORIA DETALHADA — Center-Park-SGE Migração Java

> Documentação completa do processo de migração do monolito Python FastAPI
> para 6 microserviços Java Spring Boot + Kubernetes.

---

## Índice

1. [🏗️ Visão Geral da Arquitetura](#1-️-visão-geral-da-arquitetura)
2. [📦 Microserviços](#2--microserviços)
3. [🗄️ Modelo de Dados](#3-️-modelo-de-dados)
4. [📋 Pendências](#4--pendências)
5. [🔧 Stack Tecnológica](#5--stack-tecnológica)
6. [💾 Estratégia de Persistência](#6--estratégia-de-persistência)
7. [📜 Changelog de Sessões](#7--changelog-de-sessões)

---

## 1. 🏗️ Visão Geral da Arquitetura

### Arquitetura Alvo

```
                    INTERNET
                        │
                    ┌───▼───┐
                    │ NGINX │  ← Load Balancer / Gateway
                    │ :443  │
                    └───┬───┘
                        │
              ┌─────────┼─────────┐
              │         │         │
         ┌────▼──┐ ┌───▼───┐ ┌───▼───┐
         │auth-  │ │regis- │ │accounts-receivable
         │login  │ │trations│ │accounts-payable
         └───┬───┘ └───┬───┘ └───┬───┘
             │         │         │
         ┌───▼─────────▼─────────▼───┐
         │      PostgreSQL           │
         │  (schemas separados)      │
         └───────────┬───────────────┘
                     │
              ┌──────▼──────┐
              │    Redis    │
              │  (sessões)  │
              └─────────────┘
```

### Estratégia de Banco

- **1 instância PostgreSQL** com schemas separados por microserviço
- Cada serviço acessa APENAS seu schema
- Dados compartilhados via API REST (não via banco)

### Estratégia de Comunicação

| Tipo | Tecnologia | Onde usar |
|------|-----------|-----------|
| REST síncrono | HTTP/JSON | Requisições diretas entre serviços |
| Eventos (futuro) | RabbitMQ/Kafka | Baixa de contas → recalcular balance |
| Gateway | Spring Cloud Gateway | Roteamento /api/* para cada MS |

---

## 2. 📦 Microserviços

### cp-auth-login
- **Responsabilidade:** Autenticação, JWT, sessões Redis, health check
- **Entidades:** User, Tenant
- **Endpoints:** `POST /api/auth/register`, `POST /api/auth/login`,
  `POST /api/auth/refresh`, `POST /api/auth/logout`, `GET /api/health/*`
- **Dependências:** PostgreSQL (schema `auth`), Redis
- **Status:** 🚧 Não iniciado

### cp-registrations
- **Responsabilidade:** Cadastro de clientes e bancos
- **Entidades:** Cliente, Banco, BankLayout
- **Endpoints:** CRUD `/api/clientes`, CRUD `/api/banks`
- **Dependências:** PostgreSQL (schema `registrations`)
- **Status:** 🚧 Não iniciado

### cp-accounts-receivable
- **Responsabilidade:** Contas a receber (mensalidades)
- **Entidades:** ContaReceber
- **Endpoints:** CRUD `/api/contas-receber`, `POST /{id}/baixar`
- **Dependências:** PostgreSQL (schema `receivable`)
- **Status:** 🚧 Não iniciado

### cp-accounts-payable
- **Responsabilidade:** Contas a pagar (despesas)
- **Entidades:** ContaPagar
- **Endpoints:** CRUD `/api/contas-pagar`, `POST /{id}/baixar`
- **Dependências:** PostgreSQL (schema `payable`)
- **Status:** 🚧 Não iniciado

### cp-manager
- **Responsabilidade:** Dashboard, saldos, ledger, APM
- **Entidades:** ContaCorrente, Balance
- **Endpoints:** `/api/dashboard/*`, `/api/balance/*`, `/api/conta-corrente/*`
- **Dependências:** PostgreSQL (schema `manager`), Redis (cache)
- **Status:** 🚧 Não iniciado

### cp-cnab
- **Responsabilidade:** Upload e processamento de arquivos CNAB
- **Entidades:** CnabFile
- **Endpoints:** `POST /api/cnab/upload`, `GET /api/cnab/files`
- **Dependências:** PostgreSQL (schema `cnab`), disco
- **Status:** 🚧 Não iniciado

---

## 3. 🗄️ Modelo de Dados

Ver `utils/analise_inicial_center_park-sge.txt` para detalhes completos.

**Resumo:** 9 entidades + 1 tabela associativa

| Entidade | Schema | Serviço |
|----------|--------|---------|
| Tenant | auth | cp-auth-login |
| User | auth | cp-auth-login |
| Cliente | registrations | cp-registrations |
| Banco | registrations | cp-registrations |
| BankLayout | registrations | cp-registrations |
| cliente_banks | registrations | cp-registrations |
| ContaReceber | receivable | cp-accounts-receivable |
| ContaPagar | payable | cp-accounts-payable |
| ContaCorrente | manager | cp-manager |
| Balance | manager | cp-manager |
| CnabFile | cnab | cp-cnab |

---

## 4. 📋 Pendências

### 🔴 FASE 1 — FUNDAÇÃO
- [ ] Setup workspace Java + Maven parent POM
- [ ] Estrutura base de cada microserviço (Spring Boot Initializr)
- [ ] cp-auth-login: autenticação JWT + Redis + PostgreSQL
- [ ] cp-registrations: CRUD clientes + bancos
- [ ] API Contracts (OpenAPI) compartilhados

### 🟡 FASE 2 — NEGÓCIO
- [ ] cp-accounts-receivable: CRUD + baixa de mensalidades
- [ ] cp-accounts-payable: CRUD + baixa de despesas
- [ ] cp-manager: dashboard + ledger imutável + balance
- [ ] cp-cnab: upload + processamento + parser CNAB400
- [ ] Integração frontend React com novos endpoints

### 🟢 FASE 3 — INFRA & DEVOPS
- [ ] Dockerfile para cada microserviço
- [ ] docker-compose para dev local
- [ ] Kind cluster (Kubernetes local)
- [ ] Helm charts
- [ ] GitHub Actions CI/CD
- [ ] ArgoCD GitOps
- [ ] Deploy VPS

---

## 5. 🔧 Stack Tecnológica

### Backend (Java)
| Tecnologia | Versão | Uso |
|-----------|--------|-----|
| Java | 17+ | Runtime |
| Spring Boot | 3.x | Framework |
| Spring Security | 6.x | Autenticação JWT |
| Spring Data JPA | 3.x | ORM + PostgreSQL |
| Spring Data Redis | 3.x | Sessões/cache |
| Flyway | 9.x | Migrations |
| Maven | 3.9+ | Build |
| JUnit 5 + Mockito | - | Testes |
| Testcontainers | - | Testes integração |
| Bucket4j | - | Rate limiting |
| Spring Cloud Gateway | 4.x | API Gateway |

### Frontend (mantido)
| Tecnologia | Versão |
|-----------|--------|
| React | 19 |
| Vite | 8 |
| Tailwind CSS | 4 |
| shadcn/ui | - |
| TanStack Query | 5 |
| Axios | 1.x |

### Infra
| Tecnologia | Uso |
|-----------|-----|
| Docker | Containerização |
| Kind | Kubernetes local |
| Helm | Package manager |
| ArgoCD | GitOps |
| GitHub Actions | CI/CD |

---

## 6. 💾 Estratégia de Persistência

### Nível 1 — InsightsRancarabosEAfins.txt
📁 `/home/ivan/Documentos/Projetos/java/center-park/InsightsRancarabosEAfins.txt`
- Organograma dos projetos
- Estratégia híbrida documentada
- Pendências consolidadas
- Sessão de retomada pós-travamento

### Nível 2 — MONITORIA_DETALHADA.md (este arquivo)
📁 `/home/ivan/Documentos/Projetos/java/center-park/monitoring/MONITORIA_DETALHADA.md`
- Changelog de sessões (rodapé)
- Arquitetura detalhada
- Status de cada microserviço

### Nível 3 — Whale Memory
🐳 Comando: `remember scope=project type=reference name=<nome>`
- Snapshots rápidos de contexto
- Fatos importantes do projeto
- Decisões arquiteturais

### Script de Apoio
🛠️ `monitoring/scripts/auto-save-session.sh`
```bash
sh monitoring/scripts/auto-save-session.sh "mensagem do save"
```

---

## 7. 📜 Changelog de Sessões

| Data | Sessão | Descrição |
|------|--------|-----------|
| 30/06/2026 | 🚀 Início do Projeto | Criação do workspace center-park Java, análise completa do monolito original (432 linhas), definição dos 6 microserviços, setup dos 3 níveis de persistência, Whale memory salva |
| 30/06/2026 | 🎯 Fase 1-2 cp-auth-login | Planejamento aprovado (17KB), auto-save executado |
| 30/06/2026 | ☕ Fase 3 cp-auth-login | Implementação completa: 32 arquivos (pom, Security JWT, JPA, Redis, Flyway, AuthService, SessionService, Controllers, ExceptionHandler, testes) |
| 30/06/2026 | 🧪 Fase 4 cp-auth-login | 37 testes unitários criados em 5 classes (AuthService 9, JwtTokenProvider 7, SessionService 8, AuthController 7, UserRepository 6) |
| 30/06/2026 | 🐳 Estratégia Docker Compose | Decisão: híbrido com profiles (infra/services/frontend/all). Dockerfile cp-auth-login criado. docker-compose.yml com include dos 3 compose files. Schemas separados via init-db.sql |
| 30/06/2026 | 🔌 Portas ajustadas | Infra dedicada: PostgreSQL :15432, Redis :16379, auth-login :8087, frontend :8089. Demais :8082-8086 livres. Atualizado .env.example, compose files e application.yml |
| 03/07/2026 | 🏗️ Lab K8s ServerSpace | 2 VPS provisionadas (4GB RAM cada). K3s cluster (1 server + 1 agent). Ferramentas: NGINX Ingress, Cert-Manager, MinIO Standalone, Gitea (SQLite), ArgoCD. Roteiro salvo em /home/ivan/Documentos/Projetos/java/laboratorio/utils/fase_instalacao.txt |
| 06/07/2026 | 📦 Repositório lab-k8s-serverspace | Projeto do lab organizado e publicado no GitHub (github.com/ivanvicentef5/lab-k8s-serverspace). Estrutura: scripts/, helm-values/, terraform/, docs/, infra/. Remote: SSH. Pendente: reinstalar Gitea, conectar ArgoCD, deploy cp-auth-login |
| 06/07/2026 | 🐙 Gitea reinstalado + ArgoCD GitOps | Gitea limpo (residuos PostgreSQL/Valquey removidos) e reinstalado com SQLite. Usuario admin: ivan. Repo lab-k8s-serverspace espelhado via mirror. ArgoCD conectado ao GitHub (Synced/Healthy). GitOps flow funcionando. Pendente: corrigir VXLAN, deploy cp-auth-login |
| 06/07/2026 | 🔧 VXLAN corrigido | Flannel no VPS-2 reconfigurado de enp0s5 (publico) para enp0s6 (privado). Comunicacao cross-node restaurada. DNS interno do cluster voltou a funcionar. |
| 06/07/2026 | 🚀 Deploy cp-auth-login no K8s | MVP do Center-Park no cluster! PostgreSQL 15 + Redis 7 + cp-auth-login rodando. Imagem ghcr.io/ivanvicentef5/cp-auth-login:latest (local). Testes: /api/health (200), /api/auth/login (200 com JWT). ArgoCD: Synced + Healthy. Ingress: auth.10.0.1.2.nip.io |
| 06/07/2026 | 🤖 Gitea Actions Runner | Runner k8s-runner-01 instalado e registrado (act_runner v0.6.1). Modo Docker (socket montado). Workflow #8 executado com sucesso (echo hello). Pendencia: corrigir CoreDNS (plugin kubernetes quebrado), criar workflow CI completo |

---

> **Última atualização:** 30/06/2026 — Início do Projeto
>
> **ShowRRasco!** 🛹🔥

---
## 🚀 Changelog — 19 a 21/07/2026

| Data | Ação | Detalhes |
|------|------|----------|
| 19/07 | ✅ CoreDNS resolvido | VXLAN VPS-1 em enp0s6, 3 testes DNS OK |
| 19/07 | 🆕 cp-registrations | 33/33 testes, Docker, CI, 100% Cachalote |
| 20/07 | 🔧 cp-auth-login API Key | URL fixa, nova key, 151 métricas, 100% coverage |
| 20/07 | 🆕 cp-accounts-receivable | 19/19 testes, K8s, 100% Cachalote |
| 21/07 | 🆕 cp-accounts-payable | 15/15 testes, K8s, 100% Cachalote |
| 21/07 | 🆕 cp-manager | 5/5 testes, K8s, 100% Cachalote |
| 21/07 | 🆕 cp-cnab | 3/3 testes, K8s, 100% Cachalote |
| 21/07 | 📦 Monorepo GitHub | github.com/ivanvicentef5/center-park-java |
| 21/07 | 📚 Documentação | CACHALOTE_INTEGRATION.md, contexto crítico, TEST_REPORTs |

| pós-21/07 | 🐳 ImagePullBackOff resolvido | ghcr-pull-secret criado, cachalote-api-keys recriado com 6 chaves, deployments com imagePullSecrets. 5/6 MS rodando no K8s |
| 23/07 | 🛡️ Host Header + CCS Capture | CachaloteFilter.extractHost(), MetricHttpClient com host nas métricas/traces. 15 testes unitários. Pendente: rebuild imagem docker cachalote-agent |
| 23/07 | 🔑 Fix API Key cp-auth-login 401 | Deployment usava chave do CCS. Corrigido para a chave correta (7XSc5zI0...). Pod restartado. 74.529 métricas, 497 tipos |
| 26/07 | 🆕 Bet-Park (Python) | Novo projeto: github.com/ivanvicentef5/bet-park. Python 3.11+ · FastAPI · SQLAlchemy async · React 19 · Tailwind v4. 47 arquivos, sem Cachalote |

**Byamba 🐎 — ShowRRasco! 🛹🔥**
