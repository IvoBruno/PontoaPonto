-- Database: pontoaponto

-- 1. CRIAÇÃO DAS TABELAS COM CONSTRAINTS
CREATE TABLE IF NOT EXISTS escala_trabalho (
    id BIGSERIAL PRIMARY KEY,
    descricao VARCHAR(255) NOT NULL,
    carga_horaria_minutos INTEGER NOT NULL CHECK (carga_horaria_minutos > 0),
    minutos_tolerancia INTEGER DEFAULT 10
);

CREATE TABLE IF NOT EXISTS funcionario (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    matricula VARCHAR(255) UNIQUE NOT NULL,
    cod_escala BIGINT NOT NULL,
    CONSTRAINT fk_escala FOREIGN KEY (cod_escala) REFERENCES escala_trabalho(id)
);

CREATE TABLE IF NOT EXISTS registro_ponto (
    id BIGSERIAL PRIMARY KEY,
    cod_func BIGINT NOT NULL,
    data_hora TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    tipo_registro INTEGER NOT NULL CHECK (tipo_registro IN (0, 1)), -- 0: Entrada, 1: Saída
    CONSTRAINT fk_funcionario_registro FOREIGN KEY (cod_func) REFERENCES funcionario(id)
);

CREATE TABLE IF NOT EXISTS resumo_diario (
    id BIGSERIAL PRIMARY KEY,
    cd_func BIGINT NOT NULL,
    data DATE NOT NULL,
    minutos_trabalhados INTEGER DEFAULT 0,
    tipo_divergencia INTEGER DEFAULT 0,
    minutos_divergencia INTEGER DEFAULT 0,
    status INTEGER DEFAULT 0,
    CONSTRAINT fk_funcionario_resumo FOREIGN KEY (cd_func) REFERENCES funcionario(id)
);

-- 2. DADOS DE TESTE (Mínimo 10 por tabela)
INSERT INTO escala_trabalho (descricao, carga_horaria_minutos, minutos_tolerancia) VALUES
('Padrão 8h', 480, 10), ('Reduzida 6h', 360, 5), ('Estágio 4h', 240, 5),
('Administrativo 8h', 480, 15), ('Noturna 8h', 480, 10), ('Manutenção 12h', 720, 15),
('Suporte 6h', 360, 10), ('Gerência 8h', 480, 0), ('Jovem Aprendiz 4h', 240, 5),
('Limpeza 8h', 480, 10);

INSERT INTO funcionario (nome, matricula, cod_escala) VALUES
('Ana Silva', 'MAT001', 1), ('Bruno Souza', 'MAT002', 1), ('Carlos Edu', 'MAT003', 2),
('Daniela Costa', 'MAT004', 3), ('Eduardo Lima', 'MAT005', 4), ('Fernanda Dias', 'MAT006', 5),
('Gabriel Moura', 'MAT007', 6), ('Helena Reis', 'MAT008', 7), ('Igor Santos', 'MAT009', 8),
('Juliana Melo', 'MAT010', 1);

INSERT INTO registro_ponto (cod_func, data_hora, tipo_registro) VALUES
(1, '2026-05-11 08:00:00', 0), (1, '2026-05-11 17:00:00', 1),
(2, '2026-05-11 08:05:00', 0), (2, '2026-05-11 17:05:00', 1),
(3, '2026-05-11 10:00:00', 0), (3, '2026-05-11 16:00:00', 1),
(4, '2026-05-11 13:00:00', 0), (4, '2026-05-11 17:00:00', 1),
(5, '2026-05-11 09:00:00', 0), (5, '2026-05-11 18:00:00', 1);

INSERT INTO resumo_diario (cd_func, data, minutos_trabalhados, tipo_divergencia, minutos_divergencia, status) VALUES
(1, '2026-05-11', 480, 0, 0, 1), (2, '2026-05-11', 480, 0, 0, 1),
(3, '2026-05-11', 360, 0, 0, 1), (4, '2026-05-11', 240, 0, 0, 1),
(5, '2026-05-11', 480, 0, 0, 1), (6, '2026-05-11', 480, 2, 10, 2),
(7, '2026-05-11', 720, 0, 0, 1), (8, '2026-05-11', 360, 0, 0, 1),
(9, '2026-05-11', 480, 0, 0, 1), (10, '2026-05-11', 450, 3, 30, 2);

-- 3. CONSULTAS DEMONSTRANDO RELACIONAMENTOS

-- Consulta 1: Relação de funcionários e os detalhes de suas escalas
SELECT f.nome, f.matricula, e.descricao, e.carga_horaria_minutos
FROM funcionario f
INNER JOIN escala_trabalho e ON f.cod_escala = e.id;

-- Consulta 2: Histórico de marcações de ponto (Entradas e Saídas) formatado
SELECT f.nome, r.data_hora, 
       CASE WHEN r.tipo_registro = 0 THEN 'Entrada' ELSE 'Saída' END as movimento
FROM registro_ponto r
INNER JOIN funcionario f ON r.cod_func = f.id
ORDER BY r.data_hora DESC;

-- Consulta 3: Relatório de funcionários com divergências no dia (Atraso/Hora Extra)
SELECT f.nome, rd.data, rd.minutos_trabalhados, rd.minutos_divergencia
FROM resumo_diario rd
INNER JOIN funcionario f ON rd.cd_func = f.id
WHERE rd.minutos_divergencia > 0;
-- ==========================================
-- ETAPA 2: LOGICA DO BANCO (FUNCTIONS, VIEWS, TRIGGERS)
-- Sistema: PontoAPonto
-- Data: 19/05/2026
-- ==========================================

-- 1. TABELA DE AUDITORIA (Para o Trigger de Auditoria)
CREATE TABLE IF NOT EXISTS log_registro_ponto (
    id BIGSERIAL PRIMARY KEY,
    cod_registro BIGINT,
    cod_func BIGINT,
    operacao VARCHAR(20) NOT NULL, -- INSERT, UPDATE, DELETE
    data_operacao TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    usuario VARCHAR(100) DEFAULT CURRENT_USER
);

-- 2. FUNCTIONS

-- Function 1: Retorno de valor (Busca nome por ID)
CREATE OR REPLACE FUNCTION fn_get_nome_funcionario(p_id BIGINT)
RETURNS VARCHAR AS $$
DECLARE
    v_nome VARCHAR;
BEGIN
    SELECT nome INTO v_nome FROM funcionario WHERE id = p_id;
    RETURN COALESCE(v_nome, 'Funcionário não encontrado');
    END;
    $$ LANGUAGE plpgsql;

    -- Function 2: Lógica Condicional
 (Calcula status do resumo baseado em minutos)
-- Status: 0 - Pendente, 1 - OK, 2 - Divergência
CREATE OR REPLACE FUNCTION fn_determinar_status_ponto(p_minutos_trab INTEGER, p_carga_horaria INTEGER, p_tolerancia INTEGER)
RETURNS INTEGER AS $$
BEGIN
    IF p_minutos_trab >= (p_carga_horaria - p_tolerancia) AND p_minutos_trab <= (p_carga_horaria + p_tolerancia) THEN
        RETURN 1; -- OK
    ELSE
        RETURN 2; -- Divergência
    END IF;
END;
$$ LANGUAGE plpgsql;

-- Function 3/Procedure: (Processa resumos diários pendentes)
CREATE OR REPLACE PROCEDURE pr_processar_resumos_dia(p_data DATE)
AS $$
DECLARE
    r_func RECORD;
    v_minutos_totais INTEGER;
    v_entrada TIMESTAMP;
    v_saida TIMESTAMP;
    v_carga_minutos INTEGER;
    v_tolerancia INTEGER;
    v_status INTEGER;
    v_divergencia INTEGER;
BEGIN
    -- Loop por todos os funcionários
    FOR r_func IN SELECT f.id, e.carga_horaria_minutos, e.minutos_tolerancia 
                  FROM funcionario f 
                  JOIN escala_trabalho e ON f.cod_escala = e.id 
    LOOP
        -- Tenta pegar a primeira entrada e a última saída do dia
        SELECT MIN(data_hora) INTO v_entrada FROM registro_ponto 
        WHERE cod_func = r_func.id AND data_hora::DATE = p_data AND tipo_registro = 0;
        
        SELECT MAX(data_hora) INTO v_saida FROM registro_ponto 
        WHERE cod_func = r_func.id AND data_hora::DATE = p_data AND tipo_registro = 1;

        IF v_entrada IS NOT NULL AND v_saida IS NOT NULL THEN
            -- Calcula minutos trabalhados (simplificado: diferença entre primeira entrada e última saída)
            v_minutos_totais := EXTRACT(EPOCH FROM (v_saida - v_entrada))/60;
            
            -- Determina divergência
            v_divergencia := ABS(v_minutos_totais - r_func.carga_horaria_minutos);
            
            -- Determina status usando a function anterior
            v_status := fn_determinar_status_ponto(v_minutos_totais, r_func.carga_horaria_minutos, r_func.minutos_tolerancia);

            -- Insere ou Atualiza resumo_diario
            INSERT INTO resumo_diario (cd_func, data, minutos_trabalhados, minutos_divergencia, status)
            VALUES (r_func.id, p_data, v_minutos_totais, v_divergencia, v_status)
            ON CONFLICT (id) DO UPDATE -- Note: id is serial, on conflict data/cd_func would be better if unique index existed
            SET minutos_trabalhados = v_minutos_totais,
                minutos_divergencia = v_divergencia,
                status = v_status;
        END IF;
    END LOOP;
END;
$$ LANGUAGE plpgsql;

-- 3. VIEWS

-- View 1:(Detalhes completos do ponto)
CREATE OR REPLACE VIEW vw_relatorio_ponto_detalhado AS
SELECT 
    f.nome,
    f.matricula,
    e.descricao AS escala,
    rd.data,
    rd.minutos_trabalhados,
    rd.minutos_divergencia,
    CASE 
        WHEN rd.status = 1 THEN 'OK'
        WHEN rd.status = 2 THEN 'Divergência'
        ELSE 'Pendente'
    END AS situacao
FROM resumo_diario rd
JOIN funcionario f ON rd.cd_func = f.id
JOIN escala_trabalho e ON f.cod_escala = e.id;

-- View 2: (Divergências do dia de hoje)
CREATE OR REPLACE VIEW vw_divergencias_hoje AS
SELECT 
    nome, 
    data, 
    minutos_divergencia 
FROM vw_relatorio_ponto_detalhado
WHERE minutos_divergencia > 0 AND data = CURRENT_DATE;

-- 4. TRIGGERS 

-- Trigger 1: Auditoria (Log de novos registros de ponto)
CREATE OR REPLACE FUNCTION tg_fn_audit_ponto()
RETURNS TRIGGER AS $$
BEGIN
    IF (TG_OP = 'INSERT') THEN
        INSERT INTO log_registro_ponto (cod_registro, cod_func, operacao)
        VALUES (NEW.id, NEW.cod_func, 'INSERT');
    ELSIF (TG_OP = 'UPDATE') THEN
        INSERT INTO log_registro_ponto (cod_registro, cod_func, operacao)
        VALUES (NEW.id, NEW.cod_func, 'UPDATE');
    ELSIF (TG_OP = 'DELETE') THEN
        INSERT INTO log_registro_ponto (cod_registro, cod_func, operacao)
        VALUES (OLD.id, OLD.cod_func, 'DELETE');
    END IF;
    RETURN NULL;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_audit_registro_ponto
AFTER INSERT OR UPDATE OR DELETE ON registro_ponto
FOR EACH ROW EXECUTE FUNCTION tg_fn_audit_ponto();

-- Trigger 2: Validação (Impede registro de ponto no futuro)
CREATE OR REPLACE FUNCTION tg_fn_validar_data_ponto()
RETURNS TRIGGER AS $$
BEGIN
    IF NEW.data_hora > CURRENT_TIMESTAMP + INTERVAL '1 minute' THEN
        RAISE EXCEPTION 'Não é possível registrar ponto em data/hora futura.';
    END IF;
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_validar_ponto_futuro
BEFORE INSERT OR UPDATE ON registro_ponto
FOR EACH ROW EXECUTE FUNCTION tg_fn_validar_data_ponto();

-- ==========================================
-- DEMONSTRAÇÃO E TESTES
-- ==========================================

-- 1. Testando Functions
SELECT fn_get_nome_funcionario(1) AS nome_func_1;
SELECT fn_determinar_status_ponto(485, 480, 10) AS status_ok; -- Esperado 1
SELECT fn_determinar_status_ponto(450, 480, 10) AS status_divergencia; -- Esperado 2

-- 2. Testando Procedure (Processar dados de teste do create_db.sql)
CALL pr_processar_resumos_dia('2026-05-11');

-- 3. Visualizando Views
SELECT * FROM vw_relatorio_ponto_detalhado;
SELECT * FROM vw_divergencias_hoje;

-- 4. Testando Trigger de Auditoria
INSERT INTO registro_ponto (cod_func, data_hora, tipo_registro) 
VALUES (1, CURRENT_TIMESTAMP, 0);

SELECT * FROM log_registro_ponto ORDER BY data_operacao DESC LIMIT 1;

-- 5. Testando Trigger de Validação (Deve falhar)
-- INSERT INTO registro_ponto (cod_func, data_hora, tipo_registro) 
-- VALUES (1, '2027-01-01 08:00:00', 0);
