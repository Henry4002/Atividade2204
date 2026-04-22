package org.example.Classes;

import java.sql.SQLOutput;
import java.util.List;

public class Alunos extends Pessoa{
    double soma = 0;
    private int matricula;
    private double[] notas = new double[3];

    public Alunos(String nome, long cpf, int matricula, double[] notas) {
        super(nome, cpf);
        this.matricula = matricula;
        this.notas = notas;
    }

    public Alunos(String nome, long cpf, int matricula, List<Double> notas) {
        super(nome, cpf);
        this.matricula = matricula;

    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public double[] getNotas() {
        return notas;
    }

    public void setNotas(double[] notas) {
        this.notas = notas;
    }

    @Override
    public void exibirDados(){
        String exibeInfo = """
                ===DADOS ALUNO===
                Nome: %s
                Matrícula: %d
                CPF: %d
                """.formatted(getNome(),getMatricula(),getCpf());
        System.out.println(exibeInfo);
    }

    public double calcularMedia(){


        for(double nota : notas){
            soma += nota;
        }
       return soma / notas.length;
    }


    public void situacao(){
        if (soma/ notas.length >= 7){
            System.out.println("Aprovado");
        }
        else if(soma/ notas.length <=6.9 || soma/ notas.length >=5){
            System.out.println("Recuperação");
        }

        else{
            System.out.println("Reprovado");
        }

    }
}
