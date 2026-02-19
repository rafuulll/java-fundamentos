import java.util.Scanner;

public class media {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double[] numeros = new double[5];
        double soma = 0;

        for(int i=0; i<5; i++) {
            System.out.println("Digite um número: ");
            numeros[i] = scanner.nextDouble();
            soma += numeros[i];
        }

        double media = soma/5;

        System.out.println("A média é: " + media);

        scanner.close();
    }
}