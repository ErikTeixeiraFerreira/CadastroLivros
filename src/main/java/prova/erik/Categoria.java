package prova.erik;

public class Categoria {
    private int id;
    private String nome;

    public Categoria(int id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public Categoria(){}
    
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
    
    public void salvar(){
        System.out.println("Salvando Categoria");
    }
    public void alterar(){
        System.out.println("Alterando Categoria");
    }
    public void excluir(){
        System.out.println("Excluindo Categoria");
    }
    public void pesquisar(){
        System.out.println("Pesquisando Categoria");
    }

    @Override 
    public String toString(){
        return this.nome;
    }
}
