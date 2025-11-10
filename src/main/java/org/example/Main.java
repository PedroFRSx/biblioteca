package org.example;

public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();

        //Cadastrando Livros e Usuários

        Livro l1 = new Livro(10L, "A Arte da Guerra", "Sun Tzu", "123-AA", 1990, 5);
        Livro l2 = new Livro(20L, "Padrões de Projeto", "GOF", "456-B", 2000,3) ;
        Livro l3 = new Livro(30L, "Java e POO Avançado", "Autor J.", "789-C", 2020, 2);

        biblioteca.cadastrarLivro(l1);
        biblioteca.cadastrarLivro(l2);
        biblioteca.cadastrarLivro(l3);

        Estudante est1 = new Estudante("Alice (Estudante)", 101L); // Limite 3
        Professor prof1 = new Professor("Dr. Roberto (Professor)", 201L); // Limite 10

        biblioteca.cadastrarUsuario(est1);
        biblioteca.cadastrarUsuario(prof1);

        System.out.println("ESTOQUE INICIAL");
        System.out.println(l1);
        System.out.println(l2);
        System.out.println("------------------------\n");

        //Demonstração de Empréstimos e Polimorfismo

        System.out.println("TESTE DA ALICE (LIMITE DE 3)");
        biblioteca.realizarEmprestimo(l1.getIsbn(), est1.getIdUsuario()); // 1º
        biblioteca.realizarEmprestimo(l2.getIsbn(), est1.getIdUsuario()); // 2º
        biblioteca.realizarEmprestimo(l3.getIsbn(), est1.getIdUsuario()); // 3º

        // Falha (limite de 3)
        biblioteca.realizarEmprestimo(l3.getIsbn(), est1.getIdUsuario());

        System.out.println("\nEmpréstimos de Alice: " + est1.getNumeroEmprestimos());

        // Sucesso
        System.out.println("\nTESTE DO PROFESSOR (LIMITE DE 10)");
        biblioteca.realizarEmprestimo(l3.getIsbn(), prof1.getIdUsuario());

        // Demonstração de Devolução
        System.out.println("\nDEVOLUÇÃO");
        biblioteca.realizarDevolucao(l1.getIsbn(), est1.getIdUsuario());
        System.out.println("Empréstimos de Alice após devolução: " + est1.getNumeroEmprestimos());
    }
}