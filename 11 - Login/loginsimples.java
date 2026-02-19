import java.util.Scanner;

public class loginsimples {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String usuario = "rafael";
        String senha = "senha123";
        byte tentativas = 3;
        boolean acesso = false;

        do {
            System.out.println("Digite seu usuário: ");
            String usuarioLogin = scanner.nextLine();
            
            System.out.println("Digite sua senha: ");
            String senhaLogin = scanner.nextLine();
            
            if(usuario.equals(usuarioLogin) && senha.equals(senhaLogin)) {
                acesso = true;
                break;      
            } else {
                System.out.println("Usuário ou senha inválidos");
                tentativas--;
            }
            
        } while(tentativas > 0);

        if(acesso) {
            System.out.println("Acesso permitido!");
        } else {
            System.out.println("Suas tentativas acabaram");
            System.out.println("Conta bloqueada");
        }

        scanner.close();
    }
}
