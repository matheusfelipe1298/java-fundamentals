import java.util.Scanner;
import java.util.ArrayList;

public class Biblioteca {

    private int idCT = 1;
    private ArrayList<Livro> livros = new ArrayList<>();

    public static void mostrarMenu() {
        System.out.println("==== BIBLIOTECA ====");
        System.out.println("1 - Cadastrar livro");
        System.out.println("2 - Listar livros");
        System.out.println("3 - Buscar livro");
        System.out.println("4 - Emprestar livro");
        System.out.println("5 - Devolver livro");
        System.out.println("0 - Sair");
        System.out.println("Escolha uma opção:");
    }

    public void listarLivros() {
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado");
            return;
        }

        System.out.println("==== LIVROS ====");

        for (Livro livro : livros) {
            System.out.println("Nome: " + livro.getNome());
            System.out.println("Autor: " + livro.getAutor());
            System.out.println("ID: " + livro.getId());
            System.out.println("Disponibilidade: " + livro.getDisponibilidade());
            System.out.println("--------------------");
        }
    }

    public void cadastrarLivro(Scanner leia) {
        System.out.println("Nome do livro:");
        String nomeLivro = leia.nextLine();

        System.out.println("Autor:");
        String autor = leia.nextLine();

        int id = idCT;
        idCT++;

        Livro livro = new Livro(nomeLivro, autor, id, "disponivel");

        livros.add(livro);

        System.out.println("Livro cadastrado!");
        System.out.println("ID: " + id);
    }

    public void buscarLivro(Scanner leia) {
        boolean encontrado = false;

        System.out.println("Digite o ID do livro:");
        int idBusca = leia.nextInt();

        for (Livro livro : livros) {
            if (livro.getId() == idBusca) {
                encontrado = true;

                System.out.println("Livro encontrado!");
                System.out.println("Nome: " + livro.getNome());
                System.out.println("Autor: " + livro.getAutor());
                System.out.println("ID: " + livro.getId());
                System.out.println("Disponibilidade: " + livro.getDisponibilidade());
                break;
            }
        }

        if (!encontrado) {
            System.out.println("Livro não encontrado");
        }
    }

    public void emprestarLivro(Scanner leia) {
        boolean encontrado = false;

        System.out.println("Digite o ID:");
        int idBusca = leia.nextInt();

        for (Livro livro : livros) {
            if (livro.getId() == idBusca) {
                encontrado = true;

                if (livro.getDisponibilidade().equals("disponivel")) {
                    livro.setDisponibilidade("emprestado");
                    System.out.println("Livro emprestado!");
                } else {
                    System.out.println("Livro já emprestado");
                }

                break;
            }
        }

        if (!encontrado) {
            System.out.println("Livro não encontrado");
        }
    }

    public void devolverLivro(Scanner leia) {
        boolean encontrado = false;

        System.out.println("Qual o ID do livro?");
        int idBusca = leia.nextInt();

        for (Livro livro : livros) {
            if (livro.getId() == idBusca) {
                encontrado = true;

                if (livro.getDisponibilidade().equals("emprestado")) {
                    livro.setDisponibilidade("disponivel");
                    System.out.println("Livro devolvido!");
                } else {
                    System.out.println("Livro já está disponível");
                }

                break;
            }
        }

        if (!encontrado) {
            System.out.println("Livro não encontrado");
        }
    }

    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();

        int opcao = 1;

        while (opcao != 0) {
            mostrarMenu();
            opcao = leia.nextInt();
            leia.nextLine();

            switch (opcao) {
                case 1:
                    biblioteca.cadastrarLivro(leia);
                    break;

                case 2:
                    biblioteca.listarLivros();
                    break;

                case 3:
                    biblioteca.buscarLivro(leia);
                    break;

                case 4:
                    biblioteca.emprestarLivro(leia);
                    break;

                case 5:
                    biblioteca.devolverLivro(leia);
                    break;

                case 0:
                    System.out.println("Saindo da biblioteca...");
                    break;

                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        }

        leia.close();
    }
}

class Livro {

    private String nome;
    private String autor;
    private String disponibilidade;
    private int id;

    public Livro(String nome, String autor, int id, String disponibilidade) {
        this.nome = nome;
        this.autor = autor;
        this.id = id;
        this.disponibilidade = disponibilidade;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getAutor() {
        return autor;
    }

    public String getDisponibilidade() {
        return disponibilidade;
    }

    public void setDisponibilidade(String disponibilidade) {
        this.disponibilidade = disponibilidade;
    }
}
