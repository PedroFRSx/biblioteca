package org.example;

public class Estudante extends Usuario {
    private static final int LIMITE_LIVROS = 3;

  public Estudante(String nome, Long idUsuario) {
      super(nome, idUsuario);
  }

  @Override
  public boolean podeEmpresta(){
      return getNumeroEmprestimos() < LIMITE_LIVROS;
  }



}
