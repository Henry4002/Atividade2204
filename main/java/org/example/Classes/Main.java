package org.example.Classes;

public class Main {

    public static void main(String[] args) {
        double[] notas1 = {7.5, 8.0, 9.0};
        Alunos a1 = new Alunos(
                "João Elis",
                14800060680L,
                1209,
                notas1
        );

        double[] notas2 = {2.0, 1.2, 9.0};
        Alunos a2 = new Alunos(
                "Gabriel Monteiro",
                19832748298L,
                1293,
                notas2
        );

        Professores p1 = new Professores(
                "Luís Gonçalves",
                109292392817L
        );

        p1.setDisciplina("Programação Orientada a Objetos");
        p1.setSalario(4500.00);

        Turmas t1 = new Turmas(
                1029,
                "Um Mês",
                p1
        );

        t1.adicionarAluno(a1);
        t1.adicionarAluno(a2);

        System.out.println("========== ALUNO 1 ==========");
        a1.exibirDados();
        System.out.println("Média: " + a1.calcularMedia());
        a1.situacao();

        System.out.println();

        System.out.println("========== ALUNO 2 ==========");
        a2.exibirDados();
        System.out.println("Média: " + a2.calcularMedia());
        a2.situacao();

        System.out.println();

        p1.exibirDados();

        System.out.println();

        t1.exibirDados();
    }
}