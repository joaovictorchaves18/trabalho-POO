package biblioteca;
public class Main {
    public static void main(String[] args) {

        Biblioteca b = new Biblioteca();

        // usuários
        Usuario a = new Aluno(1, "Ana", "ana@email");
        Usuario p = new Professor(2, "Carlos", "carlos@email");

        b.cadastrarUsuario(a);
        b.cadastrarUsuario(p);

        // materiais
        b.cadastrarMaterial(new Livro(1, "Java Básico", 2020, 2, "João"));
        b.cadastrarMaterial(new Livro(2, "Estruturas", 2021, 1, "Maria"));
        b.cadastrarMaterial(new Revista(3, "Tech", 2024, 1, 10));
        b.cadastrarMaterial(new Ebook(4, "POO Java", 2023, 1, "PDF", 5));

        // listar
        b.listarUsuarios();
        b.listarMateriais();

        // empréstimos válidos
        b.emprestar(1, 1, 1);
        b.emprestar(2, 1, 2);
        b.emprestar(3, 1, 3);
        b.emprestar(4, 2, 4);

        // tentativa inválida
        try {
            b.emprestar(5, 1, 4);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }

        System.out.println("Sistema executado com sucesso!");
    }
}
