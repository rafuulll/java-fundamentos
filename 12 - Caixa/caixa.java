import java.util.Scanner;

public class caixa {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        byte option = 0;
        int saldo = 1000;
        int num;

        do {
            System.out.println("1 - Ver Saldo");
            System.out.println("2 - Depositar");
            System.out.println("3 - Sacar");
            System.out.println("4 - Sair");
            option = scanner.nextByte();

            switch (option) {
                case 1:
                    System.out.println("Saldo: " + saldo + "R$");
                    break;
                case 2:
                    System.out.println("Quanto você quer depositar?");
                    num = scanner.nextInt();
                    if (num <= 0) {
                        System.out.println("Não foi possível fazer o deposito!");
                    } else {
                        saldo += num;
                        System.out.println("Deposito feito com sucesso!");
                    }
                    break;
                case 3:
                    System.out.println("Quanto você quer sacar?");
                    num = scanner.nextInt();
                    if(num > saldo || num < 0) {
                        System.out.println("Não foi possível fazer os saque!");
                    } else{
                        saldo -= num;
                        System.out.println("Saque feito com sucesso!");
                    }
                    break;
                case 4:
                    break;
                default:
                    System.out.println("Escolha uma opção válida!");
                    break;
            }
        } while(option != 4);

        System.out.println("Fim do programa!");
        scanner.close();

    }
}
