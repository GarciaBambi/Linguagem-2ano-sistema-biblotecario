/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ao.universidade.poo.biblioteca;

/**
 *
 * @author Garcia Bmbi
 */
import java.time.LocalDate;

public class Livro {
    private String titulo;
    private String autor;
    private String isbn; // esperamos ISBN com 13 caracteres
    private boolean disponivel = true;
    private LocalDate dataEmprestimo;
    private LocalDate prazoDevolucao;

    


    public Livro(String titulo, String autor, String isbn) {
        setTitulo(titulo);
        setAutor(autor);
        setIsbn(isbn);
    }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) {
        if (titulo == null || titulo.isBlank()) throw new IllegalArgumentException("Título inválido");
        this.titulo = titulo;
    }

    public String getAutor() { return autor; }
    public void setAutor(String autor) {
        if (autor == null || autor.isBlank()) throw new IllegalArgumentException("Autor inválido");
        this.autor = autor;
    }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) {
        if (isbn == null || isbn.length() != 13) throw new IllegalArgumentException("ISBN deve ter 13 caracteres");
        this.isbn = isbn;
    }

    public boolean isDisponivel() { return disponivel; }

    public boolean emprestar() {
    if (disponivel) {
        disponivel = false;
        dataEmprestimo = LocalDate.now();
        prazoDevolucao = dataEmprestimo.plusDays(7); // prazo de 7 dias
        return true;
    }
    return false;
}

   public void devolver() {
    disponivel = true;
    dataEmprestimo = null;
    prazoDevolucao = null;
}
public boolean estaAtrasado() {
    return !disponivel && prazoDevolucao != null && LocalDate.now().isAfter(prazoDevolucao);
}
    public String info() {
    return titulo + " - " + autor + " ISBN: " + isbn +
           " Disponível: " + (disponivel ? "Sim" : "Não") +
           (dataEmprestimo != null ? " | Empréstimo: " + dataEmprestimo : "") +
           (prazoDevolucao != null ? " | Devolução: " + prazoDevolucao : "");
}

    @Override
    public String toString() {
        return info();
    }
}

