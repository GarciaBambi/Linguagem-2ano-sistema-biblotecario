/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ao.universidade.poo.biblioteca;

/**
 *
 * @author Garcia Bmbi
 */
import java.util.ArrayList;
import java.util.List;

public class Aluno {
    private String nome;
    private String numeroMatricula;
    private String curso;
    private List<Livro> emprestimos = new ArrayList<>();
    private static final int LIMITE_EMPRESTIMOS = 3;

    public Aluno(String nome, String numeroMatricula, String curso) {
        setNome(nome);
        setNumeroMatricula(numeroMatricula);
        setCurso(curso);
    }

    public String getNome() { return nome; }
    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) throw new IllegalArgumentException("Nome inválido");
        this.nome = nome;
    }

    public String getNumeroMatricula() { return numeroMatricula; }
    public void setNumeroMatricula(String numeroMatricula) {
        if (numeroMatricula == null || numeroMatricula.isBlank()) throw new IllegalArgumentException("Matrícula inválida");
        this.numeroMatricula = numeroMatricula;
    }

    public String getCurso() { return curso; }
    public void setCurso(String curso) {
        if (curso == null) curso = "";
        this.curso = curso;
    }

    public List<Livro> getEmprestimos() {
        return new ArrayList<>(emprestimos); // devolve cópia para preservar encapsulamento
    }

public boolean matricularLivro(Livro livro) {

    if (emprestimos.size() >= LIMITE_EMPRESTIMOS) {
        System.out.println("Limite de empréstimos atingido.");
        return false;
    }

    if (livro.emprestar()) {
        emprestimos.add(livro);
        System.out.println(nome + " emprestou o livro.");
        return true;
    } else {
        System.out.println("Livro indisponível.");
        return false;
    }
}
    public boolean devolverLivro(Livro livro) {
        if (livro == null) throw new IllegalArgumentException("Livro nulo");
        boolean removed = emprestimos.remove(livro);
        if (removed) livro.devolver();
        return removed;
    }

    public String mostrarEmprestimos() {
        if (emprestimos.isEmpty()) return nome + " não tem empréstimos.";
        StringBuilder sb = new StringBuilder(nome + " tem os seguintes livros:\n");
        for (Livro l : emprestimos) sb.append(" - ").append(l.info()).append("\n");
        return sb.toString();
    }

    @Override
    public String toString() {
        return nome + " (" + numeroMatricula + ") - " + curso;
    }
}
