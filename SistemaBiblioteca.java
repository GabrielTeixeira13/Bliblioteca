/**
 * Classe principal para demonstrar o sistema de biblioteca
 */
public class SistemaBiblioteca {
    public static void main(String[] args) {
        // Criando a biblioteca
        Biblioteca biblioteca = new Biblioteca();
        
        // Criando alguns livros
        Livro livro1 = new Livro("1984", "George Orwell", 1949, 29.90, true);
        Livro livro2 = new Livro("Dom Casmurro", "Machado de Assis", 1899, 25.50, true);
        Livro livro3 = new Livro("O Cortiço", "Aluísio Azevedo", 1890, 22.00, true);
        Livro livro4 = new Livro("Java: Como Programar", "Paul Deitel", 2016, 89.90, true);
        
        // Adicionando livros à biblioteca
        biblioteca.adicionarLivro(livro1);
        biblioteca.adicionarLivro(livro2);
        biblioteca.adicionarLivro(livro3);
        biblioteca.adicionarLivro(livro4);
        
        System.out.println("=== SISTEMA DE BIBLIOTECA ===\n");
        
        // Listando todos os livros
        biblioteca.listarTodosLivros();
        
        // Calculando valor total
        System.out.println("Valor total dos livros: R$ " + 
                         String.format("%.2f", biblioteca.calcularValorTotal()));
        System.out.println();
        
        // Emprestando um livro
        System.out.println("Emprestando o livro '1984'...");
        livro1.emprestar();
        
        // Listando livros disponíveis
        biblioteca.listarLivrosDisponiveis();
        
        // Buscando um livro
        System.out.println("\nBuscando livro 'Dom Casmurro':");
        Livro livroEncontrado = biblioteca.buscarLivroPorTitulo("Dom Casmurro");
        if (livroEncontrado != null) {
            System.out.println("Livro encontrado: " + livroEncontrado.getTitulo() + 
                             " - " + livroEncontrado.getAutor());
            System.out.println("Idade do livro: " + livroEncontrado.obterIdade(2025) + " anos");
        }
        
        // Aplicando desconto
        System.out.println("\nAplicando desconto de 15% no livro 'Java: Como Programar'");
        System.out.println("Preço antes: R$ " + String.format("%.2f", livro4.getPreco()));
        livro4.aplicarDesconto(15);
        System.out.println("Preço após desconto: R$ " + String.format("%.2f", livro4.getPreco()));
        
        // Devolvendo um livro
        System.out.println("\nDevolvendo o livro '1984'...");
        livro1.devolver();
        
        // Listando livros disponíveis novamente
        biblioteca.listarLivrosDisponiveis();
        
        // Informações da biblioteca
        System.out.println("\nInformações da biblioteca:");
        System.out.println("Quantidade de livros: " + biblioteca.getQuantidadeLivros());
        System.out.println("Capacidade máxima: " + biblioteca.getCapacidadeMaxima());
    }
}
