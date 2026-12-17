package ebook200exercicios.capitulo3;
import java.util.Scanner;
/*Exercício 18: Maior de Três Números
Desenvolva um programa que leia três números inteiros e exiba o maior deles. */

public class Ex18 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Digite 3 núemros inteiros.");
        int num1 = scanner.nextInt();
        int num2 = scanner.nextInt();
        int num3 = scanner.nextInt();

        if(num1 > num2 && num1 > num3){
            System.out.println(num1 +" é o maior.");
        } else if(num2 > num1 && num2 > num3){
            System.out.println(num2 + " é o maior");
        } else{
            System.out.println(num3 + " é o maior.");
        }

        scanner.close();
    }
}
