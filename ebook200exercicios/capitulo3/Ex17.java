package ebook200exercicios.capitulo3;
import java.util.Scanner;
/*Exercício 17: Verificação de Paridade
Escreva um programa que leia um número inteiro e exiba se ele é par ou ímpar.
Dica: Você pode utilizar a divisão de resto, com o operador %. */

public class Ex17 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Digite um número para ver se ele é par ou ímpar.");
        int num = scanner.nextInt();

        if(num % 2 == 0){
            System.out.println(num + " é par.");
        } else{
            System.out.println(num + " é ímpar.");
        }

        scanner.close();
    }
}
