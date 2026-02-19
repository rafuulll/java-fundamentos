import java.util.Scanner;

public class fatorial {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
    
        System.out.print("Digite um número para ver seu fatorial: ");
        int numero = scanner.nextInt();
        int fat = 1;
    
        for(int i=1; i<=numero; i++) {
            System.out.print(i);
            if(i<numero) {
                System.out.print(" x ");
            }
            fat *= i;

        }
        System.out.println(" = " + fat);
    
        scanner.close();
    }
}
