package Exercício.treino_seção_17;

public class ContaCorrente {
    private String titular;
    private  double saldo;
    private double limiteSaque;

    public ContaCorrente(String titular, double saldo, double limiteSaque){
        this.titular = titular;
        this.saldo = saldo;
        this.limiteSaque = limiteSaque;
    }

    public String getExibirInfo(){
        return "O titular é " + this.getTitular() + ", o saldo é " + this.getSaldo() + " e o limite do saque é " + this.getLimiteSaque();
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public double getLimiteSaque() {
        return limiteSaque;
    }

    public void setLimiteSaque(double limiteSaque) {
        this.limiteSaque = limiteSaque;
    }

    public void depositar(double deposito){
        saldo += deposito;

        System.out.println("Foi depositado " + deposito + " e aogra se saldo é " + this.getSaldo());
    }

    public void sacar(double sacar){
        if(sacar <= limiteSaque){
            saldo -= sacar;
            System.out.println("Você sacou " + sacar + " e agora seu saldo atual é " + this.getSaldo());
        } else{
            System.out.println("Seu limite é " + this.getLimiteSaque() + ", infelismente você não tem sacar " + sacar + "$");
        }
    }

    public void exibirSaldo(){
        System.out.println("Seu saldo é " + this.getSaldo());
    }

}
