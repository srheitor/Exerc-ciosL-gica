package app;

import static core.Utils.SCANNER;

public class Main {
    public static void main(String[] args) {
        System.out.println("Olá, este reposítório serve para /n" +
                "estudo pessoal onde resolvo problemas para " +
                "treinar minha lógica de programação");

        menu();
        System.out.println("Por favor digite um número para que possa testar o código referente aquele problema: ");
        int choice = SCANNER.nextInt();

        switch (choice) {
            case 1 -> ReverseString();
            case 2 -> PlusEvenNumbers();
            case 3 -> SumArrayList();
            case 4 -> BasicCondition();
            case 5 -> Calculator();
            case 6 -> FizzBuzz();
        }


    }

    public static void menu() {
        System.out.println("01 - Código para revereter uma String");
        System.out.println("02 - Código para somar números pares");
        System.out.println("03 - Código para somar números pares em uma array list");
        System.out.println("04 - Código de condição básica");
        System.out.println("05 - Calculadora básica");
        System.out.println("06 - FizzBuzz");
    }

    public static void ReverseString() {
        System.out.println("Digite uma palavra: ");
        String originalWord = SCANNER.next();
        StringBuilder sb = new StringBuilder(originalWord);
        String reversedWord = sb.reverse().toString();

        System.out.println("palavra normal: " + originalWord);
        System.out.println("palavra reversa: " + reversedWord);
    }

    public static void PlusEvenNumbers() {
        System.out.println("Digite um número: ");
        int num = SCANNER.nextInt();
        int result = 0;

        for (int i = 0; i <= num; i++) {
            if (i % 2 == 0) {
                result += i;
            }
        }
        System.out.println("A soma dos números é: " + result);
    }

    public static void SumArrayList() {
        int[] numbers = new int[5];
        int sum = 0;

        for (int i = 1; i < numbers.length; i++) {
            if (i % 2 == 0) {
                sum += i;
            }
        }
        System.out.println("A soma dos números é: " + sum);
    }

    public static void BasicCondition() {
        System.out.println("Digite um numero: ");
        int num = SCANNER.nextInt();
        if (num > 0) {
            System.out.println("Número Positivo");
        } else if (num < 0) {
            System.out.println("Número Negativo");
        } else {
            System.out.println("Igual a 0");
        }
    }

    public static void Calculator() {
        System.out.println("Digite o primeiro número: ");
        int num1 = SCANNER.nextInt();
        System.out.println("Digite o segundo número: ");
        int num2 = SCANNER.nextInt();

        System.out.println("Selecione o que deseja: ");
        int choice = SCANNER.nextInt();

        switch (choice) {
            case 1 -> {
                System.out.println("soma: ");
                int soma = num1 + num2;
                System.out.println("O resultado da soma é: " + soma);
            }
            case 2 -> {
                System.out.println("subtração: ");
                int sub = num1 - num2;
                System.out.println("O resultado da subtração é: " + sub);
            }
            case 3 -> {
                System.out.println("divisão: ");
                int div = num1 / num2;
                System.out.println("O resultado da divisão é: " + div);
            }
            case 4 -> {
                System.out.println("multiplição: ");
                int mult = num1 * num2;
                System.out.println("O resultado da multiplição é: " + mult);
            }


        }

    }

    public static void FizzBuzz() {
        for(int i = 1;i<=50;i++){
            if(i%3==0){
                System.out.print("Fizz");

            }
            if(i%5==0){
                System.out.println("Buzz");
            }
            if(i%3!=0 && i%5!=0){
                System.out.println(i);
            }
        }
    }

}
