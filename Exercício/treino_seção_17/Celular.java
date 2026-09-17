package Exercício.treino_seção_17;

public class Celular {
    String marca;
    String modelo;
    int bateria;
    boolean ligado = false;

    void exibriInfo(){
        System.out.println("A marca do celular é: " + marca + ", o modelo é: " + modelo + " e a baretia é: " + bateria);
    }

    void ligarCelular(){

        if(!ligado){
            ligado = true;
            System.out.println("O celular está ligado!");
        } else{
            System.out.println("O celular já está ligado.");
        }

    }

    void desligarCelular(){

        if(ligado){
            ligado = false;
            System.out.println("O celular foi deligado.");
        } else{
            System.out.println("O celular já está deligado.");
        }

    }

    void gastarBeteria(int incremento){
        if(ligado){
            bateria -= incremento;
            System.out.println("A bateria foi gasta, ela agora é: " + bateria);
        } else{
            System.out.println("Para gostar a bateira primeiro você deve ligar o celular.");
        }
    }
}
