import static core.Utils.SCANNER;

public class Main {
    public static void main(String[] args) {
        System.out.println("Olá, este reposítório serve para /n" +
                           "estudo pessoal onde resolvo problemas para " +
                           "treinar minha lógica de programação");

        menu();
        System.out.println("Por favor digite um número para que possa testar o código referente aquele problema: ");
        int choice = SCANNER.nextInt();

        switch (choice){
            case 1 -> ReverseString();
            case 2 -> PlusEvenNumbers();
            case 3 -> SumArrayList();
            case 4 -> BasicCondition();
        }

    }

    public static void menu(){
        System.out.println("01 - Código para revereter uma String");
        System.out.println("02 - Código para somar números pares");
        System.out.println("03 - Código para somar números pares em uma array list");
        System.out.println("04 - Código de condição básica");
    }
    public static void ReverseString(){
        System.out.println("Digite uma palavra: ");
        String originalWord = SCANNER.next();
        StringBuilder sb = new StringBuilder(originalWord);
        String reversedWord = sb.reverse().toString();

        System.out.println("palavra normal: " + originalWord);
        System.out.println("palavra reversa: " + reversedWord);
    }
    public static void PlusEvenNumbers(){
        System.out.println("Digite um número: ");
        int num = SCANNER.nextInt();
        int result = 0;

        for (int i = 0; i <= num; i++) {
            if(i % 2 == 0){
                result += i;
            }
        }
        System.out.println("A soma dos números é: " + result);
    }
    public static void SumArrayList(){
        int[] numbers = new int[5];
        int sum = 0;

        for(int i = 1; i < numbers.length; i++){
            if(i % 2 == 0){
                sum += i;
            }
        }
        System.out.println("A soma dos números é: " + sum);
    }
    public static void BasicCondition(){
        System.out.println("Digite um numero: ");
        int num = SCANNER.nextInt();
        if(num > 0){
            System.out.println("Número Positivo");
        } else if (num < 0) {
            System.out.println("Número Negativo");
        }else{
            System.out.println("Igual a 0");
        }
    }

}

