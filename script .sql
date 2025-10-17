-- Criação do banco de dados
CREATE DATABASE IF NOT EXISTS sistemadoacao;
USE sistemadoacao;

-- Criação da tabela voluntario
CREATE TABLE voluntario (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    tipo_sanguineo VARCHAR(10),
    email VARCHAR(100) UNIQUE
);
