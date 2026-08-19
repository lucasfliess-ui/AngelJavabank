import java.util.Scanner;

public class BankAngel {
    // Atalhos psvm +  TAB

    public static void main(String[] args) {
        // sout +TAB
        System.out.println("AngelBank - Terminal do caixa");

        //Variaveis
        Scanner entrada = new Scanner(System.in);
        boolean operador_autenticado = false;


        // Constante sempre em caixa alta e iniciando em final
        final int SENHA_OPERADOR = 1234;
        System.out.println("Informe a sua senha: ");
        int senha = Integer.parseInt(entrada.nextLine());

        if (senha == SENHA_OPERADOR) {
            System.out.println("Sessão iniciada. Bem vindo");
            operador_autenticado = true;


        }else{
        System.out.println("[ALERTA!] Senha INCORRETA");
        }

        entrada.close();

        }
    }

