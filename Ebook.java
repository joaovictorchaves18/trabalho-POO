package biblioteca;
public class Ebook extends Material {
    private String formato;
    private double tamanho;

    public Ebook(int codigo, String titulo, int ano, int quantidade, String formato, double tamanho) {
        super(codigo, titulo, ano, quantidade);
        this.formato = formato;
        this.tamanho = tamanho;
    }

    public String getDetalhes() {
        return "Formato: " + formato + " | " + tamanho + "MB";
    }
}
