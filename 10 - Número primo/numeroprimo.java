import java.util.Scanner;

public class numeroprimo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Digite um número: ");
        int numero = scanner.nextInt();
        int qtdDivisivel = 0;


        for(int i=1; i<=numero; i++) {
            if(numero % i == 0) {
                qtdDivisivel++;
            }
        }

        if(numero > 1 && qtdDivisivel == 2) {
            System.out.println("É um numero primo");
        } else {
            System.out.println("Não é um número primo");
        }

        scanner.close();
    }
}
