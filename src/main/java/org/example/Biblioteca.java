package org.example;


import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<Livro> acervo;
    private List<Usuario> listaUsuarios;

    public Biblioteca() {
        this.acervo = new ArrayList<>();
        this.listaUsuarios = new ArrayList<>();
    }

    //cadastro
    public void cadastrarLivro(Livro livro) {
        this.acervo.add(livro);
    }

    public void cadastrarUsuario(Usuario usuario) {
        this.listaUsuarios.add(usuario);
    }

    //busca
    private Livro buscarLivro(String isbn){
     for (Livro livro : this.acervo) {
         if (livro.getIsbn().equals(isbn)) {
             return livro;
         }
     }
     return null;
    }

    private Usuario buscarUsuario(Long idUsuario){
        for (Usuario usuario : this.listaUsuarios) {
            if (usuario.getIdUsuario() == idUsuario) {
                return usuario;
            }
        }
        return null;
    }

    public boolean realizarEmprestimo(String isbn, Long idUsuario) {
        Livro livro = buscarLivro(isbn);
        Usuario usuario = buscarUsuario(idUsuario);

        if(livro == null || usuario == null){
            System.out.println("**ERRO** - Livro ou Usuário não encontrado.");
            return false;
        }
        if (!usuario.podeEmpresta()){
            System.out.println("**ERRO** - Limite de empréstimo (" + usuario.getNumeroEmprestimos() + ") atingido para " + usuario.getNome());
            return false;
        }
        if (livro.emprestar()){
            usuario.emprestimo(livro);
            System.out.println("SUCESSO: Livro '" + livro.getTitulo() + "' emprestado para " + usuario.getNome());
            return true;
        } else {
            System.out.println("ERRO: Livro '" + livro.getTitulo() + "' não possui cópias disponíveis.");
            return false;
        }

    }
    public boolean realizarDevolucao(String isbn, Long idUsuario) {
        Livro livro = buscarLivro(isbn);
        Usuario usuario = buscarUsuario(idUsuario);

        if (livro == null || usuario == null){
            System.out.println("ERRO: Livro ou Usuário não encontrado.");
            return false;
        }
        livro.devolver();
        usuario.removerEmprestimo(livro);
        System.out.println("SUCESSO: Livro '" + livro.getTitulo() + "' devolvido por " + usuario.getNome());
        return true;
    }

}
