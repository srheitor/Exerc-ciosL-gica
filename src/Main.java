import static core.Utils.SCANNER;

public class Main {
    public static void main(String[] args) {
        //ReverseString();

    }

    public static void ReverseString(){
        System.out.println("Digite uma palavra: ");
        String originalWord = SCANNER.next();
        StringBuilder sb = new StringBuilder(originalWord);
        String reversedWord = sb.reverse().toString();

        System.out.println("palavra normal: " + originalWord);
        System.out.println("palavra reversa: " + reversedWord);
    }
}

