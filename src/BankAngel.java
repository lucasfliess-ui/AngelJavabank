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

        for(int tentativa=1; tentativa <=3 ;tentativa++) {
            System.out.println("Informe a sua senha: ");
            int senha = Integer.parseInt(entrada.nextLine());


            if (senha == SENHA_OPERADOR) {
                System.out.println("Sessão iniciada. Bem vindo");
                operador_autenticado = true;
                break;


            } else {
                System.out.println("[ALERTA!] Senha INCORRETA");

            }
        }

        if (operador_autenticado == false){
            System.out.println("[ERRO] - Limite de tentativas excedidas ");
        }else{
            int numero_conta = 0;
            String titular = "";
            double saldo = 0;
            boolean contaAtiva = false;
            int opcao=0;

            do{
                System.out.println("Escolha uma opção: ");
                System.out.println("1- Criar/Abrir conta");
                System.out.println("2- Consultar saldo");
                System.out.println("3- Realizar depósito");
                System.out.println("4 - Realizar saque");
                System.out.println("5 - Sair");
                System.out.println("Selecione uma opção: ");
                opcao = Integer.parseInt(entrada.nextLine());

                switch(opcao){
                    case 1 -> {
                        System.out.println("Informe o número da conta: ");
                        numero_conta=Integer.parseInt(entrada.nextLine());
                        System.out.println("Informe o titular da conta: ");
                        titular = entrada.nextLine();
                        System.out.println("Informe o saldo inicial: ");
                        saldo = Double.parseDouble(entrada.nextLine());

                        while(saldo < 0){
                            System.out.println("O saldo deve ser um valor acima de ZERO");
                            System.out.println("Informe o saldo: ");
                            saldo = Double.parseDouble(entrada.nextLine());
                        }

                        contaAtiva = true;
                        System.out.println("Conta criada com sucesso!");
                    }
                    case 2 -> {
                        if(contaAtiva){
                            System.out.println("Saldo atual: R$" + saldo);
                        }else{
                            System.out.println("[ERROR]-Nenhuma conta ativa");
                        }
                    }
                    case 3 -> {}
                    case 4 -> {}
                    case 5 -> {
                        System.out.println("[FECHAMENTO] Encerrando o sistema");
                    }
                    default -> {
                        System.out.println("Opção invalida");
                    }
                }
            }while (opcao !=5);
        }

        entrada.close();

    }
}

