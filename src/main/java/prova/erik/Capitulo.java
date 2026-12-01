package prova.erik;


public class Capitulo{ 
    private int id;
    private int numero;
    private String titulo;
    private int pagina_inicial;
    private int pagina_final;
    private String resumo;

    public Capitulo(int id, int numero, String titulo, int pagina_inicial, int pagina_final, String resumo) {
        this.id = id;
        this.numero = numero;
        this.titulo = titulo;
        this.pagina_inicial = pagina_inicial;
        this.pagina_final = pagina_final;
        this.resumo = resumo;
    }

    public Capitulo(){}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getPagina_inicial() {
        return pagina_inicial;
    }

    public void setPagina_inicial(int pagina_inicial) {
        this.pagina_inicial = pagina_inicial;
    }

    public int getPagina_final() {
        return pagina_final;
    }

    public void setPagina_final(int pagina_final) {
        this.pagina_final = pagina_final;
    }

    public String getResumo() {
        return resumo;
    }

    public void setResumo(String resumo) {
        this.resumo = resumo;
    }
}