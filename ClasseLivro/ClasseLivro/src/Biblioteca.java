class Biblioteca {
    private Livro[] livros;
    private int contador;

    public Biblioteca(int capacidade) {
        livros = new Livro[capacidade];
        contador = 0;
    }
    
    public void adicionarLivro(Livro livro) {
        if (contador < livros.length) {
            livros[contador] = livro;
            contador++;
        } else {
            System.out.println("Biblioteca cheia!");
        }
    }
    
    public void emprestarLivro(String titulo) {
        for (int i = 0; i < contador; i++) {
            if (livros[i].getTitulo().equalsIgnoreCase(titulo)) {
                livros[i].emprestar();
                return;
            }
        }
        System.out.println("Livro não encontrado.");
    }
    
    public void devolverLivro(String titulo) {
        for (int i = 0; i < contador; i++) {
            if (livros[i].getTitulo().equalsIgnoreCase(titulo)) {
                livros[i].devolver();
                return;
            }
        }
        System.out.println("Livro não encontrado.");
    }
    
    public void mostrarLivros() {
        for (int i = 0; i < contador; i++) {
            String status = livros[i].isDisponivel() ? "Disponível" : "Emprestado";
            System.out.println("Título: " + livros[i].getTitulo() + " - " + status);
        }
    }
    
    public static void main(String[] args) {
        Biblioteca biblio = new Biblioteca(5);
        
        Livro l1 = new Livro("Java POO", "Samara Souza");
        Livro l2 = new Livro("Banco de Dados", "Marcia Pantoja");
        Livro l3 = new Livro("Estruturas de Dados", "Samara Souza");
        
        biblio.adicionarLivro(l1);
        biblio.adicionarLivro(l2);
        biblio.adicionarLivro(l3);
        
        biblio.mostrarLivros();
        biblio.emprestarLivro("Java POO");
        biblio.mostrarLivros();
        biblio.devolverLivro("Java POO");
        biblio.mostrarLivros();
    }
}