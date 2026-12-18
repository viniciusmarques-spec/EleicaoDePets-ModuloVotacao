-- =====================================================
-- dummy.sql  (pode rodar quantas vezes quiser)
--
-- RESET COMPLETO do banco bdeleicao:
--   1) APAGA TUDO: votos, vínculos, eleitores, candidatos e eleições
--   2) Zera os contadores (a eleição nova volta a ser a de id 1)
--   3) Cria uma eleição dummy nova e limpa:
--        1 eleição (ABERTA), 5 candidatos, 20 eleitores aptos, 0 votos
--
-- ATENÇÃO: todos os dados atuais do banco serão perdidos.
-- Login dos eleitores: matrícula 1001 a 1020, senha 123456.
-- =====================================================

USE bdeleicao;
SET NAMES utf8mb4;

-- O Workbench costuma bloquear DELETE sem WHERE; liga de volta no final.
SET @old_safe_updates = @@SQL_SAFE_UPDATES;
SET SQL_SAFE_UPDATES = 0;

-- =====================================================
-- PARTE 1: LIMPEZA TOTAL (ordem importa por causa das chaves estrangeiras)
-- =====================================================
DELETE FROM `voto`;
DELETE FROM `candidato_eleicao`;
DELETE FROM `eleitor_eleicao`;
DELETE FROM `eleitores`;
DELETE FROM `candidatopet`;
DELETE FROM `eleicao`;

ALTER TABLE `voto`              AUTO_INCREMENT = 1;
ALTER TABLE `candidato_eleicao` AUTO_INCREMENT = 1;
ALTER TABLE `eleitor_eleicao`   AUTO_INCREMENT = 1;
ALTER TABLE `eleitores`         AUTO_INCREMENT = 1;
ALTER TABLE `candidatopet`      AUTO_INCREMENT = 1;
ALTER TABLE `eleicao`           AUTO_INCREMENT = 1;

-- =====================================================
-- PARTE 2: DADOS NOVOS
-- =====================================================

-- Eleição
INSERT INTO `eleicao` (`descricao`, `data_inicio`, `data_fim`, `status`)
VALUES ('Eleição do Pet mais fofo da Sala 607 (dummy)',
        NOW(),
        DATE_ADD(NOW(), INTERVAL 30 DAY),
        'ABERTA');
SET @ideleicao = LAST_INSERT_ID();

-- Cinco candidatos (pets)
INSERT INTO `candidatopet` (`nome`, `raca`, `descricao`, `genero`, `foto`)
VALUES ('Rex', 'Golden Retriever', 'Um cachorro alegre e brincalhão', 'Macho', 'rex.png');
SET @c1 = LAST_INSERT_ID();

INSERT INTO `candidatopet` (`nome`, `raca`, `descricao`, `genero`, `foto`)
VALUES ('Thor', 'Golden Retriever', 'Adora correr no parque e buscar a bolinha', 'Macho', 'thor.jpg');
SET @c2 = LAST_INSERT_ID();

INSERT INTO `candidatopet` (`nome`, `raca`, `descricao`, `genero`, `foto`)
VALUES ('Nino', 'Vira-lata', 'Esperto, carinhoso e muito companheiro', 'Macho', 'nino.jpg');
SET @c3 = LAST_INSERT_ID();

INSERT INTO `candidatopet` (`nome`, `raca`, `descricao`, `genero`, `foto`)
VALUES ('Mel', 'Labrador', 'Calma, dócil e ótima com crianças', 'Fêmea', 'cachorro.png');
SET @c4 = LAST_INSERT_ID();

INSERT INTO `candidatopet` (`nome`, `raca`, `descricao`, `genero`, `foto`)
VALUES ('Luna', 'Poodle', 'Elegante, curiosa e cheia de energia', 'Fêmea', 'luna.jpg');
SET @c5 = LAST_INSERT_ID();

-- Liga os 5 candidatos à eleição
INSERT INTO `candidato_eleicao` (`fk_idcandidatopet`, `fk_ideleicao`)
VALUES (@c1, @ideleicao),
       (@c2, @ideleicao),
       (@c3, @ideleicao),
       (@c4, @ideleicao),
       (@c5, @ideleicao);

-- Vinte eleitores, todos aptos (matrículas 1001 a 1020, senha 123456)
INSERT INTO `eleitores` (`nome`, `matricula`, `curso`, `senha`, `apto`)
VALUES ('Ana Souza',       '1001', 'Ciência da Computação', '123456', 1),
       ('Bruno Lima',      '1002', 'Direito',               '123456', 1),
       ('Carla Mendes',    '1003', 'Administração',         '123456', 1),
       ('Daniel Costa',    '1004', 'Engenharia Civil',      '123456', 1),
       ('Eduarda Rocha',   '1005', 'Medicina Veterinária',  '123456', 1),
       ('Felipe Alves',    '1006', 'Ciência da Computação', '123456', 1),
       ('Gabriela Dias',   '1007', 'Psicologia',            '123456', 1),
       ('Heitor Gomes',    '1008', 'Direito',               '123456', 1),
       ('Isabela Nunes',   '1009', 'Zootecnia',             '123456', 1),
       ('João Pereira',    '1010', 'Engenharia Civil',      '123456', 1),
       ('Karina Reis',     '1011', 'Administração',         '123456', 1),
       ('Lucas Barros',    '1012', 'Ciência da Computação', '123456', 1),
       ('Mariana Pinto',   '1013', 'Agronomia',             '123456', 1),
       ('Nicolas Freitas', '1014', 'Direito',               '123456', 1),
       ('Olívia Campos',   '1015', 'Psicologia',            '123456', 1),
       ('Pedro Moura',     '1016', 'Medicina Veterinária',  '123456', 1),
       ('Quésia Araújo',   '1017', 'Administração',         '123456', 1),
       ('Rafael Teixeira', '1018', NULL,                    '123456', 1),
       ('Sofia Cardoso',   '1019', 'Direito',               '123456', 1),
       ('Thiago Batista',  '1020', 'Engenharia Civil',      '123456', 1);

-- Liga os 20 eleitores à eleição
INSERT INTO `eleitor_eleicao` (`fk_ideleicao`, `fk_ideleitores`)
SELECT @ideleicao, `ideleitores`
FROM `eleitores`;

-- =====================================================
-- PARTE 3: ARRUMA A CASA
-- =====================================================
SET SQL_SAFE_UPDATES = @old_safe_updates;

-- Conferência rápida: 1 eleição, 5 candidatos, 20 eleitores (20 aptos), 0 votos
SELECT
  @ideleicao AS ideleicao,
  (SELECT COUNT(*) FROM `eleicao`)                         AS eleicoes,
  (SELECT COUNT(*) FROM `candidato_eleicao`)               AS candidatos,
  (SELECT COUNT(*) FROM `eleitor_eleicao`)                 AS eleitores,
  (SELECT COUNT(*) FROM `eleitores` WHERE `apto` = 1)      AS aptos,
  (SELECT COUNT(*) FROM `voto`)                            AS votos;