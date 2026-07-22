# 🔗 Integração com Cachalote-Sonnar

> Guia de referência rápida para integrar microserviços do Center-Park Java
> com a plataforma de APM/Monitoring Cachalote-Sonnar.

---

## 🎯 O que é o Cachalote-Sonnar?

Plataforma de **APM (Application Performance Monitoring)** desenvolvida em **FastAPI (Python)** + **React**.
Responsável por coletar métricas, traces, logs e session replays dos microserviços.

- **Responsável:** Kublai 🐳
- **Projeto:** `/home/ivan/Documentos/Python_Ivan/Cachalote/Cachalote-sonnar/`
- **Docker Compose:** `docker-compose.yml` na raiz do projeto (backend + frontend + postgres + redis)

---

## 🌐 Onde está rodando (Produção)

| Componente | URL | Porta |
|------------|-----|:-----:|
| **API Backend** | `http://191.252.182.109:8090` | `8090` |
| **Frontend APM** | `http://191.252.182.109:8080/apm` | `8080` |
| PostgreSQL | postgres:5432 | `5432` |
| Redis | redis:6379 | `6379` |

> O backend está rodando em **VPS dedicada** via Docker Compose.
> Acesso externo pelo IP `191.252.182.109`.

---

## 🔑 Autenticação

### Login (usuário admin)
```
POST /api/auth/login
Body: { "email": "admin@cachalote.dev", "password": "Cachalote@2026" }
Response: { "access_token": "eyJ..." }
```

### API Key (para envio de métricas)
- **Endpoint:** `POST /api/api-keys/` (requer token de admin)
- **Body:** `{ "name": "cp-nome-do-ms", "scopes": "metrics:write" }`
- **Header de envio:** `X-API-Key: <raw_key_gerada>`
- **Escopo:** `metrics:write`

---

## 🧩 Passo a passo para integrar um novo MS

### 1. 📦 Dependência no pom.xml
```xml
<dependency>
    <groupId>com.cachalote</groupId>
    <artifactId>cachalote-agent</artifactId>
    <version>0.1.0</version>
</dependency>
```

### 2. ⚙️ Classe de Configuração
Criar `CachaloteConfig.java` no pacote `config/`:

```java
@Configuration
public class CachaloteConfig {
    @Value("${cachalote.server-url:http://localhost:8090}")
    private String serverUrl;
    @Value("${cachalote.service-name:cp-meu-ms}")
    private String serviceName;
    @Value("${cachalote.api-key:cachalote-dev-key}")
    private String apiKey;

    @Bean
    public CachaloteFilter cachaloteFilter() { ... }
    @Bean
    public FilterRegistrationBean<CachaloteFilter> cachaloteFilterRegistration(...) { ... }
}
```

### 3. 📝 Config no application.yml
```yaml
cachalote:
  server-url: ${CACHALOTE_SERVER_URL:http://191.252.182.109:8090}
  service-name: cp-meu-ms
  api-key: ${CACHALOTE_API_KEY:<api_key_aqui>}

logging:
  level:
    com.cachalote: DEBUG
```

### 4. 🔑 Criar API Key no servidor
```bash
curl -X POST http://191.252.182.109:8090/api/api-keys/ \
  -H "Authorization: Bearer <token_admin>" \
  -H "Content-Type: application/json" \
  -d '{"name":"cp-meu-ms","scopes":"metrics:write"}'
```

### 5. 🌐 Configurar .env
```env
CACHALOTE_SERVER_URL=http://191.252.182.109:8090
CACHALOTE_API_KEY=<raw_key_gerada>
```

### 6. 🐳 Docker Compose
```yaml
environment:
  CACHALOTE_SERVER_URL: ${CACHALOTE_SERVER_URL:-http://191.252.182.109:8090}
  CACHALOTE_API_KEY: ${CACHALOTE_API_KEY:-<api_key>}
```

### 7. 🚀 Build + Deploy
```bash
docker compose --profile all up -d cp-meu-ms --build
```

### 8. 📊 Gerar carga nas APIs
```bash
# Health, CRUD, listagens, erros 404
curl http://localhost:<porta>/api/health
curl http://localhost:<porta>/api/clientes
```

### 9. ✅ Verificar no Cachalote
```bash
GET /api/v1/services                          # Lista serviços
GET /api/v1/services/cp-meu-ms/coverage       # Ver coverage
GET /api/v1/services/cp-meu-ms/metrics         # Ver métricas
```

### 10. 🎯 Ativar monitoramento
```json
PUT /api/v1/services/cp-meu-ms/monitor
Body: { "operation_ids": ["id1","id2"], "monitored": true }
```

---

## 🧪 JAR local (cachalote-agent)

O `cachalote-agent` é um JAR **local** (não publicado no Maven Central).

| Localização | Descrição |
|-------------|-----------|
| `~/.m2/repository/com/cachalote/cachalote-agent/0.1.0/` | Cache local Maven |
| `cp-meu-ms/lib/cachalote-agent-0.1.0.jar` | Copiado para o Docker build |

### Dockerfile — instalação manual
```dockerfile
COPY lib/ ./lib/
RUN mvn install:install-file \
    -Dfile=lib/cachalote-agent-0.1.0.jar \
    -DpomFile=lib/cachalote-agent-0.1.0.pom \
    -DgroupId=com.cachalote \
    -DartifactId=cachalote-agent \
    -Dversion=0.1.0 \
    -Dpackaging=jar && \
    mvn dependency:go-offline -B
```

---

## ⚠️ Troubleshooting

| Problema | Causa | Solução |
|----------|-------|---------|
| Serviço não aparece no SD | API Key inválida | Criar nova key no servidor |
| `cachalote-api: Try again` | URL errada ou servidor off | Verificar CACHALOTE_SERVER_URL |
| Conexão `CLOSE_WAIT` | Servidor recebe mas key inválida | Verificar API Key |
| CachaloteFilter ClassNotFound | JAR não copiado no build | Verificar Dockerfile |
| 0 métricas | MS sem carga | Gerar requisições nas APIs |

---

## 📋 MS Integrados

| MS | Status | Coverage | API Key |
|----|--------|:--------:|---------|
| cp-auth-login | ✅ | 100% | `f3455577...` (no servidor) |
| cp-registrations | ✅ | 100% | `zvHr797Y...` (no .env) |
| cp-accounts-receivable | 🟡 Pendente | - | - |

---

> **Byamba 🐎 — Última atualização: 20/07/2026**
