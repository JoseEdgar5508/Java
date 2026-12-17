package ebook200exercicios.capitulo3;
import java.util.Scanner;
/*Desenvolva um programa que leia duas strings do usuário e verifique se elas são iguais.
Exiba uma mensagem informando o resultado da comparação. */

public class Ex21 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Digite duas palavras para receber a resposta se elas são iguais.");
        String palavra1 = scanner.nextLine(); 
        String palavra2 = scanner.nextLine();

        if(palavra1.equals(palavra2)){
            System.out.println("As palavras são iguais.");
        } else{
            System.out.println("A palavras são diferentes.");
        }

        scanner.close();
    }
}
