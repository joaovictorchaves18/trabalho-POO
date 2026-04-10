package biblioteca;
public class Livro extends Material {
    private String autor;

    public Livro(int codigo, String titulo, int ano, int quantidade, String autor) {
        super(codigo, titulo, ano, quantidade);
        this.autor = autor;
    }

    public String getDetalhes() {
        return "Autor: " + autor;
    }
}
