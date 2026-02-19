import java.util.Scanner;

public class parouimpar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Digite um numero inteiro: ");
        int parouimpar = scanner.nextInt();


        if(parouimpar % 2 == 0) {
            System.out.println("Par");
        } else {
            System.out.println("Impar");
        }
        
        scanner.close();
    }
}