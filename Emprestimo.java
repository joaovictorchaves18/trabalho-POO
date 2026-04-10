package biblioteca;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Emprestimo implements Exibivel, CalculavelMulta {

    private int id;
    private Usuario usuario;
    private Material material;
    private LocalDate dataEmprestimo;
    private LocalDate dataPrevista;
    private LocalDate dataDevolucao;

    public Emprestimo(int id, Usuario usuario, Material material) {
        this.id = id;
        this.usuario = usuario;
        this.material = material;
        this.dataEmprestimo = LocalDate.now();
        this.dataPrevista = dataEmprestimo.plusDays(usuario.getPrazoDias());
    }

    public void devolver() {
        if (dataDevolucao != null) {
            throw new RuntimeException("Já devolvido!");
        }
        dataDevolucao = LocalDate.now();
        material.devolver();
    }

    public boolean finalizado() {
        return dataDevolucao != null;
    }

    public long diasAtraso() {
        if (!finalizado()) return 0;

        long dias = ChronoUnit.DAYS.between(dataPrevista, dataDevolucao);
        return Math.max(dias, 0);
    }

    public double calcularMulta() {
        return diasAtraso() * usuario.getMultaDiaria();
    }

    public Usuario getUsuario() {
        return usuario;
    }

    @Override
    public String exibirResumo() {
        return "Emprestimo " + id + " - " + material.exibirResumo();
    }
}
