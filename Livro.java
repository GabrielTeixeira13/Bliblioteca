/**
 * Classe que representa um livro no sistema de biblioteca
 */
public class Livro {
    private String titulo;
    private String autor;
    private int anoPublicacao;
    private double preco;
    private boolean disponivel;

    /**
     * Construtor que recebe todos os parâmetros
     */
    public Livro(String titulo, String autor, int anoPublicacao, double preco, boolean disponivel) {
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacao = anoPublicacao;
        this.preco = preco;
        this.disponivel = disponivel;
    }

    // Getters
    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public double getPreco() {
        return preco;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    // Setters
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setAnoPublicacao(int anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    /**
     * Método para emprestar o livro
     */
    public void emprestar() {
        this.disponivel = false;
    }

    /**
     * Método para devolver o livro
     */
    public void devolver() {
        this.disponivel = true;
    }

    /**
     * Método que retorna a idade do livro
     * @param anoAtual ano atual para calcular a idade
     * @return idade do livro em anos
     */
    public int obterIdade(int anoAtual) {
        return anoAtual - this.anoPublicacao;
    }

    /**
     * Método que aplica desconto no preço do livro
     * @param percentual percentual de desconto (ex: 10 para 10%)
     */
    public void aplicarDesconto(double percentual) {
        if (percentual > 0 && percentual <= 100) {
            this.preco = this.preco - (this.preco * percentual / 100);
        }
    }

    @Override
    public String toString() {
        return "Livro{" +
                "titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", anoPublicacao=" + anoPublicacao +
                ", preco=" + preco +
                ", disponivel=" + disponivel +
                '}';
    }
}
