package ebook200exercicios.capitulo3;
import java.util.Scanner;
/*Crie um programa que leia três números inteiros e verifique se pelo menos um deles é
maior que 10 (usando o operador ||). Em seguida, verifique se todos são maiores que 10
(usando o operador &&). */

public class Ex22 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Digite 3 números inteiros para receber a resposta se pelo menos um é maior que 10 ou se todos são maiores que 10.");
        int num1 = scanner.nextInt();
        int num2 = scanner.nextInt();
        int num3 = scanner.nextInt();

        if(num1 > 10 || num2 > 10 || num3 > 10){
            System.out.println("Pelo menos um desses números é maior que 10.");

            if(num1 > 10 && num2 > 10 && num3 > 10){
            System.out.println("E todos eles são amiores que 10.");

        }
        } else{
            System.out.println("Nenhum deles é maior que 10.");
        }

        scanner.close();
    }
}
