package org.example;

import java.util.ArrayList;
import java.util.List;

public abstract class Usuario {


    String nome;
    Long idUsuario;
    protected List<Livro> livrosEmprestados;

    public Usuario(String nome, Long idUsuario) {
        this.nome = nome;
        this.idUsuario = idUsuario;
        this.livrosEmprestados = new ArrayList<>();
    }

    //Polimorfismo
    public abstract boolean podeEmpresta();


    public void emprestimo(Livro livro) {
        this.livrosEmprestados.add(livro);
    }

    public void removerEmprestimo(Livro livro) {
        this.livrosEmprestados.removeIf(l -> l.getIsbn().equals(livro.getIsbn()));
    }

    public int getNumeroEmprestimos() {
        return this.livrosEmprestados.size();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

}
