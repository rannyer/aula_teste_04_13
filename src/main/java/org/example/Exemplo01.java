package org.example;

import java.util.Scanner;

public class Exemplo01 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Digite seu nome: ");
        String nome = scan.next();

        System.out.println("Bem vindo, "+nome);

        System.out.println("Qual o ano que voce nasceu?");
        int ano_nascimento = scan.nextInt();

        int idade = 2026 - ano_nascimento;

        System.out.println("Sua idade é: "+idade);

        if( idade >= 18 ){
            System.out.println("Maior de idade :3");
        }else{
            System.out.println("Menor de idade :d");
        }

        System.out.println("Em que turno voce trabalha? (M-V-N)");
        String turno = scan.next();

        if( turno.equals("M")){

            System.out.println("Bom dia!");

        }else if(turno.equals("V")){

            System.out.println("Boa tarde!");

        }else if(turno.equals("N")){

            System.out.println("Boa noite!");
        }else{
            System.out.println("Turno Invalido");
        }












    }

}
