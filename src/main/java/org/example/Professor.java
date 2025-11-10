package org.example;

public class Professor extends Usuario {
    private static final int LIMITE_LIVROS = 5;
    public Professor(String nome, Long idUsuario) {
        super(nome, idUsuario);
    }

    @Override
    public boolean podeEmpresta(){
        return getNumeroEmprestimos() < LIMITE_LIVROS;
    }
}
