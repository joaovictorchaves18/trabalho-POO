package biblioteca;
public class Revista extends Material {
    private int edicao;

    public Revista(int codigo, String titulo, int ano, int quantidade, int edicao) {
        super(codigo, titulo, ano, quantidade);
        this.edicao = edicao;
    }

    public String getDetalhes() {
        return "Edição: " + edicao;
    }
}
