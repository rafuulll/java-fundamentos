import java.util.Scanner;

public class contadorparimpar {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int somapar = 0;
        int somaimpar = 0;
        int numero;

        for(int i=0; i<10; i++) {
            System.out.println("Digite um numero: ");
            numero = scanner.nextInt();
            if(numero % 2 == 0) {
                somapar += 1;
            } else {
                somaimpar += 1;
            }
        }

        System.out.println("Quantidade de numeros pares: " + somapar);
        System.out.println("Quantidade de numeros impares: " + somaimpar);

        scanner.close();
    }
}