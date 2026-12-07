# Sistema de Cadastro de Livros (Java Swing + JDBC)

Aplicação desktop desenvolvida em **Java** com interface gráfica **Swing** e persistência via **JDBC** (`PreparedStatement`) para cadastro e gerenciamento de **Autores**, **Categorias**, **Editoras**, **Livros** e **Capítulos**.

Projeto desenvolvido individualmente para atividade acadêmica, com a lógica de interface, validação e acesso a dados concentrada diretamente nas classes de tela (sem divisão em camadas como DAO, Service ou Model separadas).

---

## Funcionalidades

- **Tela Principal (`TelaPrincipal`)**:
  - Central de navegação para os módulos de **Autor**, **Categorias**, **Editora** e **Livro**.
  - Botão de **Testar Conexão BD** para verificar a conectividade com o banco de dados via `ConexaoBD`.
- **Cadastro de Autores (`TelaAutor`)**:
  - Operações de inserir, consultar/filtrar por nome (`ILIKE`), alterar e excluir registros da tabela `autor` (`id`, `nome`, `nome_mae`, `cidade_nascimento`).
- **Cadastro de Categorias (`TelaCategoria`)**:
  - Operações de inserir, consultar/filtrar por nome (`ILIKE`), alterar e excluir registros da tabela `categoria` (`id`, `nome`).
- **Cadastro de Editoras (`TelaEditora`)**:
  - Operações de inserir, consultar/filtrar por nome (`ILIKE`), alterar e excluir registros da tabela `editora` (`id`, `nome`, `editor_chefe`, `ano_fundacao`), com validação numérica para o ano de fundação.
- **Cadastro de Livros (`TelaLivro`)**:
  - Operações de inserir, consultar/filtrar por nome (`ILIKE`), alterar e excluir registros da tabela `livro` (`id`, `issn`, `nome`, `resenha`, `ano_publicacao`), vinculando **Autor**, **Categoria** e **Editora** por meio de `JComboBox`.
  - **Regra de capítulo obrigatório no cadastro**: ao salvar um livro, abre a janela modal `TelaCapitulos` para registrar ao menos um capítulo; se nenhum capítulo for cadastrado, o pré-cadastro do livro é desfeito automaticamente.
- **Gerenciamento de Capítulos (`TelaCapitulos`)**:
  - Diálogo modal vinculado a um livro (`fk_livro`) para inserir, filtrar por título (`ILIKE`), alterar e excluir capítulos (`numero`, `titulo`, `pagina_inicial`, `pagina_final`, `resumo`).
  - Valida campos obrigatórios, números positivos e intervalo de páginas (`pagina_inicial` menor ou igual a `pagina_final`), além de impedir a exclusão do último capítulo restante do livro.

---

## Tecnologias Utilizadas

- **Linguagem:** Java
- **Interface Gráfica:** Java Swing (`JFrame`, `JDialog`, `JTable`, `JComboBox`, `JTextArea`, `JOptionPane`)
- **Acesso a Dados:** JDBC (`Connection`, `PreparedStatement`, `ResultSet`)
- **Banco de Dados:** SQL relacional compatível com as consultas utilizadas nas telas (ex.: PostgreSQL com `ILIKE` e `RETURN_GENERATED_KEYS`)

---

## Estrutura das Classes (`prova.erik`)

- `App.java` — Ponto de entrada (`main`) que inicia e exibe a `TelaPrincipal`.
- `TelaPrincipal.java` — Janela inicial com acesso aos cadastros e teste de conexão com o banco.
- `TelaAutor.java` — Interface e lógica CRUD de autores.
- `TelaCategoria.java` — Interface e lógica CRUD de categorias.
- `TelaEditora.java` — Interface e lógica CRUD de editoras.
- `TelaLivro.java` — Interface e lógica CRUD de livros, carregamento de combos e fluxo de capítulos.
- `TelaCapitulos.java` — Diálogo modal para CRUD e validações dos capítulos de um livro.

> **Observação:** as classes assumem a existência de `ConexaoBD` (método estático `getConnection()`) e das classes utilizadas nos `JComboBox` de `TelaLivro` (`Autor`, `Categoria`, `Editora`), além do driver JDBC correspondente no *classpath*.

---

## Como Executar

1. Configure e inicie o banco de dados com as tabelas esperadas (`autor`, `categoria`, `editora`, `livro` e `capitulo`) e ajuste os parâmetros na classe `ConexaoBD`.
2. Garanta que o driver JDBC do banco esteja incluído nas dependências / *classpath* do projeto.
3. Compile e execute a classe `prova.erik.App` pela sua IDE ou via terminal.