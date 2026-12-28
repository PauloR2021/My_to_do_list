CREATE TABLE todo_tb(
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY ,
    tarefa VARCHAR(50) NOT NULL,
    descricao TEXT NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'PENDENTE',
    dt_inicio DATE,
    dt_fim DATE,
    dt_criacao DATE NOT NULL DEFAULT CURRENT_DATE

    CONSTRAINT ck_todo_status
        CHECK (status IN ('PENDENTE', 'EM_ANDAMENTO', 'CONCLUIDA')),

    CONSTRAINT ck_todo_datas
        CHECK (dt_fim >= dt_inicio)
)