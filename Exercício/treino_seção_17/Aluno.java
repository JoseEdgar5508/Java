package Exercício.treino_seção_17;

public class Aluno {
    private String nome;
    private String CPF;
    private  double notaFinal;

    public Aluno(String nome, String CPF, double notaFinal){
        this.nome = nome;
        this.CPF = CPF;
        this.notaFinal = notaFinal;
    }

    public String getExibirInfo(){
        return "Nome: " + this.getNome() + ", CPF: " + this.getCPF() + " e nota final: " + this.getNotaFinal();
    }

    public void setNome(String nome){

        if(nome != null && !nome.isEmpty()){
            this.nome = nome;
        } else{
            System.out.println("O nome está fazio.");
        }

    }

    public String getNome(){
        return nome;
    }

    public void setNotaFinal(double notaFinal){

        if(notaFinal >= 0 && notaFinal <= 100){
            this.notaFinal = notaFinal;
        } else{
            System.out.println("Essa nota final não existe.");
        }

    }

    public double getNotaFinal(){
        return notaFinal;
    }

    public void setCPF(String CPF){
        this.CPF = CPF;
    }

    public String getCPF(){
        return CPF;
    }

}
