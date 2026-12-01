package prova.erik;

public class Autor {
    private int id;
    private String nome;
    private String nome_mae;
    private String cidade_nascimento;

    public Autor(){}

    public Autor(int id, String nome, String nome_mae, String cidade_nascimento) {
        this.id = id;
        this.nome = nome;
        this.nome_mae = nome_mae;
        this.cidade_nascimento = cidade_nascimento;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNomeMae() {
        return nome_mae;
    }

    public void setNomeMae(String nome_mae) {
        this.nome_mae = nome_mae;
    }

    public String getCidadeNascimento() {
        return cidade_nascimento;
    }

    public void setCidadeNascimento(String cidade_nascimento) {
        this.cidade_nascimento = cidade_nascimento;
    }

    public void salvar(){
        System.out.println("Salvando Autor");
    }
    public void alterar(){
        System.out.println("Alterando Autor");
    }
    public void excluir(){
        System.out.println("Excluindo Autor");
    }
    public void pesquisar(){
        System.out.println("Pesquisando Autor");
    }

    @Override 
    public String toString(){
        return this.nome;
    }
}
