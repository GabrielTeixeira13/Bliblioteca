/**
 * Classe que representa uma biblioteca que gerencia livros
 */
public class Biblioteca {
    private final Livro[] livros;
    private int quantidadeLivros;
    private static final int CAPACIDADE_MAXIMA = 10;

    /**
     * Construtor da biblioteca
     */
    public Biblioteca() {
        this.livros = new Livro[CAPACIDADE_MAXIMA];
        this.quantidadeLivros = 0;
    }

    /**
     * Adiciona um livro à biblioteca
     * @param livro livro a ser adicionado
     * @return true se foi adicionado com sucesso, false se a biblioteca está cheia
     */
    public boolean adicionarLivro(Livro livro) {
        if (quantidadeLivros < CAPACIDADE_MAXIMA) {
            livros[quantidadeLivros] = livro;
            quantidadeLivros++;
            return true;
        }
        return false;
    }

    /**
     * Busca um livro pelo título
     * @param titulo título do livro a ser buscado
     * @return o livro encontrado ou null se não encontrado
     */
    public Livro buscarLivroPorTitulo(String titulo) {
        for (int i = 0; i < quantidadeLivros; i++) {
            if (livros[i].getTitulo().equalsIgnoreCase(titulo)) {
                return livros[i];
            }
        }
        return null;
    }

    /**
     * Lista todos os livros disponíveis na biblioteca
     */
    public void listarLivrosDisponiveis() {
        System.out.println("=== Livros Disponíveis ===");
        boolean encontrouDisponivel = false;
        
        for (int i = 0; i < quantidadeLivros; i++) {
            if (livros[i].isDisponivel()) {
                System.out.println("Título: " + livros[i].getTitulo());
                System.out.println("Autor: " + livros[i].getAutor());
                System.out.println("Ano: " + livros[i].getAnoPublicacao());
                System.out.println("Preço: R$ " + String.format("%.2f", livros[i].getPreco()));
                System.out.println("---");
                encontrouDisponivel = true;
            }
        }
        
        if (!encontrouDisponivel) {
            System.out.println("Nenhum livro disponível no momento.");
        }
    }

    /**
     * Calcula o valor total de todos os livros na biblioteca
     * @return valor total dos livros
     */
    public double calcularValorTotal() {
        double valorTotal = 0;
        for (int i = 0; i < quantidadeLivros; i++) {
            valorTotal += livros[i].getPreco();
        }
        return valorTotal;
    }

    /**
     * Lista todos os livros da biblioteca (disponíveis e emprestados)
     */
    public void listarTodosLivros() {
        System.out.println("=== Todos os Livros da Biblioteca ===");
        if (quantidadeLivros == 0) {
            System.out.println("Biblioteca vazia.");
            return;
        }
        
        for (int i = 0; i < quantidadeLivros; i++) {
            System.out.println("Título: " + livros[i].getTitulo());
            System.out.println("Autor: " + livros[i].getAutor());
            System.out.println("Ano: " + livros[i].getAnoPublicacao());
            System.out.println("Preço: R$ " + String.format("%.2f", livros[i].getPreco()));
            System.out.println("Status: " + (livros[i].isDisponivel() ? "Disponível" : "Emprestado"));
            System.out.println("---");
        }
    }

    /**
     * Retorna a quantidade atual de livros na biblioteca
     * @return quantidade de livros
     */
    public int getQuantidadeLivros() {
        return quantidadeLivros;
    }

    /**
     * Retorna a capacidade máxima da biblioteca
     * @return capacidade máxima
     */
    public int getCapacidadeMaxima() {
        return CAPACIDADE_MAXIMA;
    }
}
