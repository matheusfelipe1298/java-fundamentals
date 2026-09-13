public class Livro {

    String titulo;
    String autor;
    int paginas;
    boolean lido = false;

    void mostrarInfo() {
        System.out.println("Titulo: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Paginas: " + paginas);
        System.out.println("Lido: " + lido);
    }

    void marcarComoLido() {
        this.lido = true;
    }

    public static void main(String[] args) {

        Livro livro1 = new Livro();
        Livro livro2 = new Livro();

        livro1.titulo = "QD 1";
        livro1.autor = "Fulano 1";
        livro1.paginas = 45;
        livro1.lido = false;

        livro2.titulo = "QD 2";
        livro2.autor = "Fulano 2";
        livro2.paginas = 60;
        livro2.lido = false;

        livro1.marcarComoLido();

        livro1.mostrarInfo();
        livro2.mostrarInfo();
    }
}