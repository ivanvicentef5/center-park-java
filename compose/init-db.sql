-- =====================================================================
--  init-db.sql — Criação dos schemas por microserviço
--  Executado automaticamente no primeiro start do PostgreSQL
-- =====================================================================

-- Schema: auth (cp-auth-login)
CREATE SCHEMA IF NOT EXISTS auth;

-- Schema: registrations (cp-registrations)
CREATE SCHEMA IF NOT EXISTS registrations;

-- Schema: receivable (cp-accounts-receivable)
CREATE SCHEMA IF NOT EXISTS receivable;

-- Schema: payable (cp-accounts-payable)
CREATE SCHEMA IF NOT EXISTS payable;

-- Schema: manager (cp-manager)
CREATE SCHEMA IF NOT EXISTS manager;

-- Schema: cnab (cp-cnab)
CREATE SCHEMA IF NOT EXISTS cnab;

-- Garante permissões para o usuário centerpark
GRANT ALL ON SCHEMA auth TO centerpark;
GRANT ALL ON SCHEMA registrations TO centerpark;
GRANT ALL ON SCHEMA receivable TO centerpark;
GRANT ALL ON SCHEMA payable TO centerpark;
GRANT ALL ON SCHEMA manager TO centerpark;
GRANT ALL ON SCHEMA cnab TO centerpark;
