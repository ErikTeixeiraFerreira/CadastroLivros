CREATE TABLE IF NOT EXISTS editora(
	id SERIAL PRIMARY KEY,
	nome VARCHAR(50) NOT NULL,
	editor_chefe VARCHAR(100) NOT NULL,
	ano_fundacao int NOT NULL
);

CREATE TABLE IF NOT EXISTS categoria(
	id SERIAL PRIMARY KEY,
	nome VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS autor(
	id SERIAL PRIMARY KEY,
	nome VARCHAR(100) NOT NULL,
	nome_mae VARCHAR(100) NOT NULL,
	cidade_nascimento VARCHAR(30) NOT NULL
);

CREATE TABLE IF NOT EXISTS livro(
	id SERIAL PRIMARY KEY,
	issn int NOT NULL,
	nome VARCHAR(50) NOT NULL,
	resenha VARCHAR(200) NOT NULL,
	ano_publicacao int NOT NULL,
	
	fk_categoria int NOT NULL,
	fk_autor int NOT NULL,
	fk_editora int NOT NULL
);

CREATE TABLE IF NOT EXISTS capitulo(
	id SERIAL PRIMARY KEY,
	numero int NOT NULL,
	titulo VARCHAR(50) NOT NULL,
	pagina_inicial int NOT NULL,
	pagina_final int NOT NULL,
	resumo VARCHAR(300) NOT NULL,

	fk_livro int NOT NULL 
	
);

ALTER TABLE livro ADD CONSTRAINT fk_categoria_id
	FOREIGN KEY(fk_categoria) REFERENCES categoria (id);

ALTER TABLE livro ADD CONSTRAINT fk_autor_id
	FOREIGN KEY(fk_autor) REFERENCES autor (id);

ALTER TABLE livro ADD CONSTRAINT fk_editora_id
	FOREIGN KEY(fk_editora) REFERENCES editora (id);

ALTER TABLE capitulo ADD CONSTRAINT fk_livro_id
	FOREIGN KEY(fk_livro) REFERENCES livro (id) ON DELETE CASCADE;