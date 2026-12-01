package prova.erik;


public class Editora{
    private int id;
    private String nome;
    private String editor_chefe;
    private int ano_fundacao ;

    public Editora(){

    }
    public Editora(int id, String nome, String editor_chefer, int ano_fundacao) {
        this.id = id;
        this.nome = nome;
        this.editor_chefe = editor_chefer;
        this.ano_fundacao = ano_fundacao;
    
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
    public String getEditor_chefer() {
        return editor_chefe;
    }
    public void setEditor_chefe(String editor_chefe) {
        this.editor_chefe = editor_chefe;
    }
    public int getAno_fundacao() {
        return ano_fundacao;
    }
    public void setAno_fundacao(int ano_fundacao) {
        this.ano_fundacao = ano_fundacao;
    }

    public void salvar(){
        System.out.println("Salvando Editora");
    }
    public void alterar(){
        System.out.println("Alterando Editora");
    }
    public void excluir(){
        System.out.println("Excluindo Editora");
    }
    public void pesquisar(){
        System.out.println("Pesquisando Editora");
    }

    @Override 
    public String toString(){
        return this.nome;
    }
}