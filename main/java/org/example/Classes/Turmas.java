package org.example.Classes;

import java.util.ArrayList;
import java.util.List;

public class Turmas {

    private int codigoTurma;
    private String nomeTurma;
    private List<Alunos> listaAlunos;
    private Professores professorResponsavel;

    public Turmas(int codigoTurma, String nomeTurma, Professores professorResponsavel) {
        this.codigoTurma = codigoTurma;
        this.nomeTurma = nomeTurma;
        this.professorResponsavel = professorResponsavel;
        this.listaAlunos = new ArrayList<>();
    }

    public int getCodigoTurma() {
        return codigoTurma;
    }

    public void setCodigoTurma(int codigoTurma) {
        this.codigoTurma = codigoTurma;
    }

    public String getNomeTurma() {
        return nomeTurma;
    }

    public void setNomeTurma(String nomeTurma) {
        this.nomeTurma = nomeTurma;
    }

    public List<Alunos> getListaAlunos() {
        return listaAlunos;
    }

    public void setListaAlunos(List<Alunos> listaAlunos) {
        this.listaAlunos = listaAlunos;
    }

    public Professores getProfessorResponsavel() {
        return professorResponsavel;
    }

    public void setProfessorResponsavel(Professores professorResponsavel) {
        this.professorResponsavel = professorResponsavel;
    }

    public void adicionarAluno(Alunos aluno) {
        listaAlunos.add(aluno);
    }

    public void exibirDados() {
        System.out.println("""
                Código: %d
                Nome da Turma: %s
                Professor Responsável: %s
                """.formatted(
                codigoTurma,
                nomeTurma,
                professorResponsavel.getNome()
        ));
    }
}