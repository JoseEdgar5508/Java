package Exercício.treino_seção_17;

public class ProdutoEletronico {
    private String nome;
    private double preco;
    private int garantia;

    public ProdutoEletronico(String nome, double preco, int garantia){
        this.nome = nome;
        this.preco = preco;
        this.garantia = garantia;
    }

    public String getExibirInfo(){
        return "O nome do eletrônico é " + this.getNome() + ", o preço é " + this.getPreco() + " e a garentia é " + this.getGarantia() + " meses.";
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getGarantia() {
        return garantia;
    }

    public void setGarantia(int garantia) {
        this.garantia = garantia;
    }

    public void aplicarDesconto(double porcentagem){
        if(porcentagem > 0 && porcentagem <= 100){

            double desconto = calcularDesconto(porcentagem);

            this.preco -= desconto;

            System.out.println("Desconto de " + String.format("%.0f", porcentagem) + "% aplicado.");

            System.out.println(this.getExibirInfo());

        } else{
            System.out.println("Porcentagem inválida.");
        }
    }

    public double calcularDesconto(double porcentagem){
        return (this.preco * porcentagem) / 100;
    }
    
}
