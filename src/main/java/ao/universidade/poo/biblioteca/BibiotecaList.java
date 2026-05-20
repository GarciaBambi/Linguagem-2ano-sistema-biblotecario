/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ao.universidade.poo.biblioteca;

/**
 *
 * @author Garcia Bmbi
 * 
 */
import java.util.ArrayList;
import java.util.List;
public class BibiotecaList {

    private List<Livro> catalogo = new ArrayList<>();

    public void adicionarLivro(Livro livro) {
        catalogo.add(livro);
    }

    public void listarLivros() {
        for (Livro livro : catalogo) {
            System.out.println(livro.info());
        }
    }

    public Livro buscarPorTitulo(String titulo) {
        for (Livro livro : catalogo) {
            if (livro.getTitulo().equalsIgnoreCase(titulo)) {
                return livro;
            }
        }
        return null;
    }

    public Livro buscarPorAutor(String autor) {
        for (Livro livro : catalogo) {
            if (livro.getAutor().equalsIgnoreCase(autor)) {
                return livro;
            }
        }
        return null;
    }

    public Livro buscarPorIsbn(String isbn) {
        for (Livro livro : catalogo) {
            if (livro.getIsbn().equals(isbn)) {
                return livro;
            }
        }
        return null;
    }

    public List<Livro> getCatalogo() {
        return new ArrayList<>(catalogo);
    }
}