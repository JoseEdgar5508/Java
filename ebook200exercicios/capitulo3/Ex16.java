package ebook200exercicios.capitulo3;
import java.util.Scanner;
/*Exercício 16: Comparação Simples
Crie um programa que leia dois números inteiros e exiba se o primeiro é maior, menor ou
igual ao segundo.*/

public class Ex16 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um número.");
        int num1 = scanner.nextInt();

        System.out.println("Digite outro número.");
        int num2 = scanner.nextInt();

        if(num1 == num2){
            System.out.println("O números " + num1 + " e " + num2 + " são iguais.");
        } else if(num1 > num2){
            System.out.println(num1 + " é maior que " + num2 + ".");
        } else{
            System.out.println(num2 + " é maior que " + num1 + ".");
        }

        scanner.close();
    }
}
