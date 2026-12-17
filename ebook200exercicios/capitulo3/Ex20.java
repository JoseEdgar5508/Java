package ebook200exercicios.capitulo3;
import java.util.Scanner;
/*Escreva um programa que leia um número inteiro e verifique se ele está entre 10 e 20
(inclusive). Exiba uma mensagem informando se o número está dentro ou fora do intervalo. */

public class Ex20 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Digite qualquer número para saber se ele está entre o intervalo de 10 e 20.");
        double num = scanner.nextDouble(); 

        if(num >= 10 && num <= 20){
            System.out.println("O número está dentro o intervalo.");
        } else{
            System.out.println("O número está fora do intervalo.");

        }
        scanner.close();
    }
}
