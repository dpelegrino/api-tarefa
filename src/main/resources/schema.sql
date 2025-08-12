CREATE TABLE projeto (
                       id bigint NOT NULL AUTO_INCREMENT,
                       nome VARCHAR(250) NOT NULL,
                       PRIMARY KEY (id)
);

CREATE TABLE tarefa (
                          id bigint NOT NULL AUTO_INCREMENT,
                          titulo VARCHAR(255) NOT NULL,
                          DESCRICAO VARCHAR(255),
                          STATUS varchar(255),
                          DATA_CRIACAO DATE,
                          ID_PROJETO INT NOT NULL,
                          PRIMARY KEY (id)
);

ALTER TABLE tarefa
    ADD CONSTRAINT nome_da_restricao
        FOREIGN KEY (ID_PROJETO)
            REFERENCES projeto(id);
