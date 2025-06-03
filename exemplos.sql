create sequence sq_cliente_2
start 1
increment 1
owned by tb_cliente_2.id;

create table tb_cliente_2 (
	id bigint,
	nome varchar(50) not null,
	codigo varchar(50) not null,
	constraint pk_id_cliente_2 primary key(id)
);

select * from tb_cliente_2;
delete * from tb_cliente_2;

select * from tb_cliente_2
where codigo = '10';

drop table tb_cliente;

insert into tb_cliente values('Rodrigo', 102030);


-- Sequência para gerar IDs
CREATE SEQUENCE SQ_PRODUTO_2 START WITH 1 INCREMENT BY 1;

-- Tabela de produtos
CREATE TABLE TB_PRODUTO_2 (
    ID BIGINT PRIMARY KEY,
    CODIGO VARCHAR(50) NOT NULL UNIQUE,
    NOME VARCHAR(100) NOT NULL
);