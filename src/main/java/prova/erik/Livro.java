package prova.erik;

import java.util.ArrayList;

public class Livro {
    
    private int id;
    private int issn;
    private String nome;
    private String resenha;
    private int ano_publicacao;


    private Categoria categoria;
    private Editora editora;
    private Autor autor;

    // Composição

    private ArrayList<Capitulo> capitulos = new ArrayList<>();
    public Livro(){}

    public Livro(int id, int issn, String nome, String resenha, int ano_publicacao, Categoria categoria,
        Editora editora, Autor autor, ArrayList<Capitulo> capitulos) {
        this.id = id;
        this.issn = issn;
        this.nome = nome;
        this.resenha = resenha;
        this.ano_publicacao = ano_publicacao;
        this.categoria = categoria;
        this.editora = editora;
        this.autor = autor;
        this.capitulos = capitulos;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIssn() {
        return issn;
    }

    public void setIssn(int issn) {
        this.issn = issn;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getResenha() {
        return resenha;
    }

    public void setResenha(String resenha) {
        this.resenha = resenha;
    }

    public int getAno_publicacao() {
        return ano_publicacao;
    }

    public void setAno_publicacao(int ano_publicacao) {
        this.ano_publicacao = ano_publicacao;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public Editora getEditora() {
        return editora;
    }

    public void setEditora(Editora editora) {
        this.editora = editora;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    public ArrayList<Capitulo> getCapitulos() {
        return capitulos;
    }

    public void setCapitulos(ArrayList<Capitulo> capitulos) {
        this.capitulos = capitulos;
    }

    public void salvar(){
        System.out.println("Salvando Livro");
    }

    public void alterar(){
        System.out.println("Alterando Livro");
    }

    public void excluir(){
        System.out.println("Excluindo Livro");
    }

    public void pesquisar(){
        System.out.println("Pesquisando Livro");
    }
    
    @Override 
    public String toString(){
        return this.nome;
    }
}
