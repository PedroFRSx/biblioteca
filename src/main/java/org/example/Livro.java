package org.example;

public class Livro {

    private Long idLivro;
    private String titulo;
    private String autor;
    private String isbn;
    private int anoLancamento;
    private int copiasDisponiveis;



    public Livro(Long idLivro, String titulo, String autor, String isbn, int anoLancamento, int copiasDisponiveis) {
        this.idLivro = idLivro;
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.anoLancamento = anoLancamento;
        this.copiasDisponiveis = copiasDisponiveis;
    }

    //emprestar livro
    public boolean emprestar() {
        if (copiasDisponiveis > 0) {
            this.copiasDisponiveis--;
            return true;
        }
        return false;
    }

    //devolver livro
    public void devolver(){
        this.copiasDisponiveis++;
    }


    public Long getIdLivro() {
        return idLivro;
    }

    public void setIdLivro(Long idLivro) {
        this.idLivro = idLivro;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public int getAnoLancamento() {
        return anoLancamento;
    }

    public void setAnoLancamento(int anoLancamento) {
        this.anoLancamento = anoLancamento;
    }
    public int getCopiasDisponiveis() {
        return copiasDisponiveis;
    }

    public void setCopiasDisponiveis(int copiasDisponiveis) {
        this.copiasDisponiveis = copiasDisponiveis;
    }



    @Override
    public String toString() {
        return "Livro{" +
                "idLivro=" + idLivro +
                ", titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", isbn='" + isbn + '\'' +
                ", anoLancamento=" + anoLancamento +
                ", copiasDisponiveis=" + copiasDisponiveis +
                '}';
    }
}


