package biblioteca;
import java.util.ArrayList;

public class Biblioteca {

    private ArrayList<Usuario> usuarios = new ArrayList<>();
    private ArrayList<Material> materiais = new ArrayList<>();
    private ArrayList<Emprestimo> emprestimos = new ArrayList<>();

    public void cadastrarUsuario(Usuario u) {
        usuarios.add(u);
    }

    public void cadastrarMaterial(Material m) {
        materiais.add(m);
    }

    public Usuario buscarUsuario(int codigo) {
        return usuarios.stream()
                .filter(u -> u.getCodigo() == codigo)
                .findFirst().orElse(null);
    }

    public Material buscarMaterial(int codigo) {
        return materiais.stream()
                .filter(m -> m.getCodigo() == codigo)
                .findFirst().orElse(null);
    }

    public int contarEmprestimosAtivos(Usuario u) {
        int count = 0;
        for (Emprestimo e : emprestimos) {
            if (!e.finalizado() && e.getUsuario() == u) count++;
        }
        return count;
    }

    public void emprestar(int id, int codUsuario, int codMaterial) {
        Usuario u = buscarUsuario(codUsuario);
        Material m = buscarMaterial(codMaterial);

        if (u == null || m == null)
            throw new RuntimeException("Usuário ou material inexistente");

        if (!m.disponivel())
            throw new RuntimeException("Sem estoque");

        if (contarEmprestimosAtivos(u) >= u.getLimiteEmprestimos())
            throw new RuntimeException("Limite atingido");

        m.emprestar();
        emprestimos.add(new Emprestimo(id, u, m));
    }

    public ArrayList<Emprestimo> getEmprestimos() {
        return emprestimos;
    }

    public void listarUsuarios() {
        usuarios.forEach(u -> System.out.println(u.exibirResumo()));
    }

    public void listarMateriais() {
        materiais.forEach(m -> System.out.println(m.exibirResumo()));
    }
}
