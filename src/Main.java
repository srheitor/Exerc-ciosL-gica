import static core.Utils.SCANNER;

public class Main {
    public static void main(String[] args) {
        System.out.println("Olá, este reposítório serve para " +
                           "estudo pessoal onde resolvo problemas para " +
                           "treinar minha lógica de programação");

        System.out.println("Por favor digite um número para que possa testar o código referente aquele problema");
        int choice = SCANNER.nextInt();

        switch (choice){
            case 1 -> {
                System.out.println("Código para revereter uma String");ReverseString();
            }
            case 2 -> {
                System.out.println("Código para somar números pares");PlusEvenNumbers();
            }
        }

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

}

