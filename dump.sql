-- ============================================================
-- Dump (somente estrutura): Módulo de Votação (gerado a partir do modelo .mwb)
-- Schema: mydb | Engine: InnoDB
-- ============================================================

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

CREATE SCHEMA IF NOT EXISTS `mydb` DEFAULT CHARACTER SET utf8mb4;
USE `mydb`;

-- ------------------------------------------------------------
-- Estrutura
-- ------------------------------------------------------------
DROP TABLE IF EXISTS `voto`;
DROP TABLE IF EXISTS `candidato`;
DROP TABLE IF EXISTS `eleitor`;
DROP TABLE IF EXISTS `eleicao`;

CREATE TABLE `eleicao` (
  `ideleicao`        INT          NOT NULL AUTO_INCREMENT,
  `titulo`           VARCHAR(100) NOT NULL,
  `data_abertura`    DATETIME     NULL,
  `dataencerramento` DATETIME     NULL,
  `situacao`         ENUM('NAO_INICIADA','ABERTA','ENCERRADA') NOT NULL,
  PRIMARY KEY (`ideleicao`)
) ENGINE=InnoDB;

CREATE TABLE `eleitor` (
  `ideleitor` INT          NOT NULL AUTO_INCREMENT,
  `matricula` VARCHAR(20)  NOT NULL,
  `nome`      VARCHAR(100) NOT NULL,
  `senha`     VARCHAR(255) NOT NULL,
  `curso`     VARCHAR(60)  NULL,
  `apto`      TINYINT      NOT NULL DEFAULT 1,
  PRIMARY KEY (`ideleitor`),
  UNIQUE KEY `matricula_UNIQUE` (`matricula`)
) ENGINE=InnoDB;

CREATE TABLE `candidato` (
  `idcandidato`       INT          NOT NULL AUTO_INCREMENT,
  `nome_pet`          VARCHAR(60)  NOT NULL,
  `nome_responsavel`  VARCHAR(100) NOT NULL,
  `especie`           VARCHAR(30)  NULL,
  `descricao`         VARCHAR(255) NULL,
  `foto`              VARCHAR(255) NULL,
  `habilitado`        TINYINT      NOT NULL,
  `eleicao_ideleicao` INT          NOT NULL,
  PRIMARY KEY (`idcandidato`),
  KEY `fk_candidato_eleicao_idx` (`eleicao_ideleicao`),
  CONSTRAINT `fk_candidato_eleicao`
    FOREIGN KEY (`eleicao_ideleicao`) REFERENCES `eleicao` (`ideleicao`)
    ON DELETE NO ACTION ON UPDATE NO ACTION
) ENGINE=InnoDB;

CREATE TABLE `voto` (
  `id_voto`               INT      NOT NULL AUTO_INCREMENT,
  `data_hora`             DATETIME NOT NULL,
  `eleicao_ideleicao`     INT      NOT NULL,
  `eleitor_ideleitor`     INT      NOT NULL,
  `candidato_idcandidato` INT      NOT NULL,
  PRIMARY KEY (`id_voto`),
  KEY `fk_voto_eleicao1_idx`   (`eleicao_ideleicao`),
  KEY `fk_voto_eleitor1_idx`   (`eleitor_ideleitor`),
  UNIQUE KEY `uq_voto_eleitor_eleicao` (`eleitor_ideleitor`, `eleicao_ideleicao`),
  KEY `fk_voto_candidato1_idx` (`candidato_idcandidato`),
  CONSTRAINT `fk_voto_eleicao1`
    FOREIGN KEY (`eleicao_ideleicao`) REFERENCES `eleicao` (`ideleicao`)
    ON DELETE NO ACTION ON UPDATE NO ACTION,
  CONSTRAINT `fk_voto_eleitor1`
    FOREIGN KEY (`eleitor_ideleitor`) REFERENCES `eleitor` (`ideleitor`)
    ON DELETE NO ACTION ON UPDATE NO ACTION,
  CONSTRAINT `fk_voto_candidato1`
    FOREIGN KEY (`candidato_idcandidato`) REFERENCES `candidato` (`idcandidato`)
    ON DELETE NO ACTION ON UPDATE NO ACTION
) ENGINE=InnoDB;

SET FOREIGN_KEY_CHECKS = 1;
