import java.util.Scanner;

public class ContaBancaria {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String nome = "Murilo";
        String tipoDeConta = "Corrente";
        double saldo = (double)2500.0F;
        int i = 0;

        while(i == 0) {
            System.out.println("===MENU DE OPÇÕES===");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Receber valor");
            System.out.println("3. Transferir valor");
            System.out.println("4. Sair");
            System.out.println("Digite a operação desejada: ");
            int opcao = 0;
            opcao = entrada.nextInt();
            switch (opcao) {
                case 1:
                    System.out.println("O saldo atual é de " + saldo);
                    break;
                case 2:
                    System.out.println("Digite qual valor deseja adicionar ao seu saldo atual");
                    double adicionar = entrada.nextDouble();
                    saldo += adicionar;
                    break;
                case 3:
                    System.out.println("Digite qual valor deseja transferir: ");
                    double transferencia = entrada.nextDouble();
                    if (transferencia > saldo) {
                        System.out.println("Saldo insuficiente para realizar essa operação!");
                    } else {
                        saldo -= transferencia;
                        System.out.println("Seu saldo atual é de " + saldo);
                    }
                    break;
                case 4:
                    System.out.println("Saindo do sistema . . .");
                    i = 1;
                    break;
                default:
                    System.out.println("Digite uma opcao válida!");
            }
        }

    }
}

