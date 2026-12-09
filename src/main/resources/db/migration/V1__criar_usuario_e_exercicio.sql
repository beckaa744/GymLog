CREATE TABLE usuario (
    id          BIGSERIAL PRIMARY KEY,
    nome        VARCHAR(100) NOT NULL,
    email       VARCHAR(150) NOT NULL UNIQUE,
    senha_hash  VARCHAR(255) NOT NULL,
    criado_em   TIMESTAMP    NOT NULL DEFAULT NOW()
);

CREATE TABLE exercicio (
    id              BIGSERIAL PRIMARY KEY,
    nome            VARCHAR(150) NOT NULL,
    grupo_muscular  VARCHAR(50)  NOT NULL,
    equipamento     VARCHAR(50),
    url_imagem      VARCHAR(500),
    instrucoes      TEXT,
    id_externo      VARCHAR(50) UNIQUE,
    usuario_id      BIGINT REFERENCES usuario(id)
);