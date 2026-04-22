package org.example.Classes;

public class Professores extends Pessoa {
    private String disciplina;
    private double salario;
    public Professores(String nome, long cpf) {
        super(nome, cpf);
    }

    public String getDisciplina() {
        return disciplina;
    }

    public void setDisciplina(String disciplina) {
        this.disciplina = disciplina;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    @Override
    public void exibirDados() {
        String exibeInfo = """
                ===DADOS ALUNO===
                Nome: %s
                Disciplina: %s
                CPF: %d
                Salário: %.2f
                """.formatted(getNome(),getDisciplina(),getCpf(),getSalario());
        System.out.println(exibeInfo);
    }
}
