-- locadora_db.sql
CREATE DATABASE IF NOT EXISTS locadora_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE locadora_db;

CREATE TABLE IF NOT EXISTS filme (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  titulo VARCHAR(150),
  categoria VARCHAR(80),
  ano INT,
  sinopse TEXT
);

CREATE TABLE IF NOT EXISTS cliente (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  nome VARCHAR(150),
  email VARCHAR(120),
  telefone VARCHAR(30)
);

CREATE TABLE IF NOT EXISTS emprestimo (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  filme_id BIGINT,
  cliente_id BIGINT,
  data_emprestimo DATE,
  data_devolucao DATE,
  CONSTRAINT fk_filme FOREIGN KEY (filme_id) REFERENCES filme(id),
  CONSTRAINT fk_cliente FOREIGN KEY (cliente_id) REFERENCES cliente(id)
);
