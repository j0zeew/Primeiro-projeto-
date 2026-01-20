import java.util.Scanner;

public class SistemaLogin {
    // Constantes para configuração
    private static final String USER_CORRETO = "admin";
    private static final String SENHA_CORRETA = "1234";
    private static final int MAX_TENTATIVAS = 3;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int tentativas = 0;
        boolean logado = false;

        System.out.println("--- BEM-VINDO AO SISTEMA ---");

        while (tentativas < MAX_TENTATIVAS && !logado) {
            System.out.print("Usuário: ");
            String user = scanner.nextLine();

            System.out.print("Senha: ");
            String pass = scanner.nextLine();

            if (user.equals(USER_CORRETO) && pass.equals(SENHA_CORRETA)) {
                System.out.println("\n✅ Login bem-sucedido! Bem-vindo.");
                logado = true;
            } else {
                tentativas++;
                int restam = MAX_TENTATIVAS - tentativas;
                System.out.println("❌ Incorreto. Tentativas restantes: " + restam);
            }
        }

        if (!logado) {
            System.out.println("\n🚫 Acesso bloqueado por excesso de tentativas.");
        }

        scanner.close();
    }
}