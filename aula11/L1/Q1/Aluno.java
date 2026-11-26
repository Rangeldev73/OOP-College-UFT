package aula11.L1.Q1;

public class Aluno {

    private static final double PESO_PROVA = 2.5;
    private static final double PESO_TRABALHO = 2.0;
    private static final double MEDIA_APROVACAO_DIRETA = 7.0;
    private static final double MEDIA_APROVACAO_FINAL = 5.0;

    private String matricula;
    private String nome;
    private double n1;
    private double n2;
    private double ntrabalho;

    public Aluno(String matricula, String nome, double n1, double n2, double ntrabalho) {
        this.matricula = matricula;
        this.nome = nome;
        this.n1 = n1;
        this.n2 = n2;
        this.ntrabalho = ntrabalho;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getNome() {
        return nome;
    }

    public double getN1() {
        return n1;
    }

    public double getN2() {
        return n2;
    }

    public double getNtrabalho() {
        return ntrabalho;
    }

    public double media() {
        double somaPesos = (PESO_PROVA * 2) + PESO_TRABALHO;
        return ((n1 * PESO_PROVA) + (n2 * PESO_PROVA) + (ntrabalho * PESO_TRABALHO)) / somaPesos;
    }

    public double precisaFinal() {
        double m = media();
        if(m >= MEDIA_APROVACAO_DIRETA) {
            return 0;
        }
        return (MEDIA_APROVACAO_FINAL * 2) - m;
    }
}
