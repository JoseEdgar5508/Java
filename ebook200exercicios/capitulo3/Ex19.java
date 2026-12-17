package ebook200exercicios.capitulo3;
import java.util.Scanner;
/*Crie um programa que leia a idade de uma pessoa e verifique se ela é elegível para votar
(idade igual ou superior a 18 anos). */

public class Ex19 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Diga a sua idade para sabermos se você pode votar.");
        int idade = scanner.nextInt();

        if(120 > idade && idade >= 18){
            System.out.println("Parabéns, você pode votar.");
        } else if(idade < 18){
            System.out.println("Você é menor de idade e por isso não pode votar.");
        } else{
            System.out.println("A idade pode ser inexistente, de uma pessoa morta ou pode ser uma número não aceito como idade.");
        }
        
        scanner.close();
    }
}
