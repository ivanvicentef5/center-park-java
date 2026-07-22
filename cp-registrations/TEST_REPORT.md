================================================================================
RELATÓRIO DE TESTES — cp-registrations
================================================================================
Data: 19/07/2026
Responsável: Byamba 🐎
Projeto: Center-Park Java — Microserviço #2
================================================================================

1. RESUMO
================================================================================
  Status: ✅ APROVADO — 33/33 TESTES PASSARAM
  Build:  BUILD SUCCESS (Maven)
  Cobertura: Repository (10) + Service (14) + Controller (9) = 33 testes

2. DETALHAMENTO DOS TESTES
================================================================================

2.1 ClienteRepositoryTest (6 testes) — DataJpaTest com H2
--------------------------------------------------------------------------------
  ✔ shouldCreateAndFindByUuid
    → Cria cliente, verifica ID+UUID gerados, busca por UUID
  ✔ shouldFindByTenantIdAndCpfCnpj
    → Verifica busca única por tenant + CPF/CNPJ
  ✔ shouldListActiveClientsWithPagination
    → Paginação com filtro de ativos (isActive=true)
  ✔ shouldSearchByNome
    → Busca case-insensitive por nome contendo
  ✔ shouldSoftDeleteCliente
    → Soft delete: marca deleted_at; @SQLRestriction oculta da busca
  ✔ shouldCheckExistenceByCpfCnpj
    → existsByTenantIdAndCpfCnpj retorna true/false

2.2 BancoRepositoryTest (4 testes) — DataJpaTest com H2
--------------------------------------------------------------------------------
  ✔ shouldCreateAndFindByUuid
    → Cria banco, verifica ID+UUID, busca por UUID
  ✔ shouldFindByCodigoBanco
    → Busca única por código do banco (ex: "001")
  ✔ shouldListWithPagination
    → Listagem paginada findAll
  ✔ shouldCheckExistenceByCodigo
    → existsByCodigoBanco retorna true/false

2.3 ClienteServiceTest (7 testes) — Mockito + JUnit 5
--------------------------------------------------------------------------------
  ✔ shouldListClientes
    → Lista paginada de clientes com dados mockados
  ✔ shouldFindByUuid
    → Busca por UUID retorna dados corretos
  ✔ shouldThrowWhenUuidNotFound
    → UUID inexistente → ResourceNotFoundException (404)
  ✔ shouldCreateCliente
    → Criação com dados válidos, verifica retorno
  ✔ shouldThrowWhenDuplicateCpf
    → CPF duplicado → DuplicateResourceException (409)
  ✔ shouldCreateClienteWithBancos
    → Criação com vínculo N:N de bancos
  ✔ shouldSoftDeleteCliente
    → Remoção marca deleted_at no cliente

2.4 BancoServiceTest (7 testes) — Mockito + JUnit 5
--------------------------------------------------------------------------------
  ✔ shouldListBancos
    → Lista paginada de bancos com dados mockados
  ✔ shouldFindByUuid
    → Busca por UUID retorna dados corretos
  ✔ shouldThrowWhenUuidNotFound
    → UUID inexistente → ResourceNotFoundException (404)
  ✔ shouldCreateBanco
    → Criação com dados válidos
  ✔ shouldThrowWhenDuplicateCodigo
    → Código duplicado → DuplicateResourceException (409)
  ✔ shouldDeleteBancoWithoutClients
    → Banco sem clientes vinculados → delete OK
  ✔ shouldThrowWhenDeletingBancoWithClients
    → Banco com clientes → BusinessRuleException (422)

2.5 ClienteControllerTest (6 testes) — WebMvcTest com MockMvc
--------------------------------------------------------------------------------
  ✔ shouldListClientes
    → GET /api/clientes → 200 com lista paginada
  ✔ shouldGetClienteByUuid
    → GET /api/clientes/{uuid} → 200 com dados do cliente
  ✔ shouldReturn404WhenNotFound
    → GET /api/clientes/{uuid} inválido → 404
  ✔ shouldCreateCliente
    → POST /api/clientes com JSON válido → 201
  ✔ shouldValidateRequiredFields
    → POST /api/clientes sem campos obrigatórios → 422
  ✔ shouldDeleteCliente
    → DELETE /api/clientes/{uuid} → 200

2.6 BancoControllerTest (3 testes) — WebMvcTest com MockMvc
--------------------------------------------------------------------------------
  ✔ shouldListBancos
    → GET /api/banks → 200 com lista paginada
  ✔ shouldCreateBanco
    → POST /api/banks com JSON válido → 201
  ✔ shouldValidateRequiredFields
    → POST /api/banks sem campos obrigatórios → 422

3. TECNOLOGIAS UTILIZADAS
================================================================================
  - JUnit 5 (jupiter)        → Framework de testes
  - Mockito                  → Mocks para serviços
  - H2 (modo PostgreSQL)     → Banco em memória para repository tests
  - MockMvc (WebMvcTest)     → Testes de controller via HTTP simulado
  - Spring Boot Test         → @DataJpaTest, @WebMvcTest, @ActiveProfiles
  - Maven Surefire           → Executor e relatório XML

4. COMANDO PARA RE-EXECUTAR
================================================================================
  cd /home/ivan/Documentos/Projetos/java/center-park/cp-registrations
  ./mvnw clean test

================================================================================
FIM DO RELATÓRIO
================================================================================
