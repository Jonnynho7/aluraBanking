import java.util.Scanner;

public class Bank {

    static Scanner leitor = new Scanner(System.in);
    static int escolhaUser;
    static boolean estaRodando = true;
    static String nome  = "João Vitor";
    static String tipoConta = "Corrente";
    static double saldo = 0;

    static void main() {





        while(estaRodando){
            System.out.println("**************************");
            System.out.println("Bem-Vindo ao Alura Banking");
            System.out.println("**************************");
            System.out.println("Escolha uma das opções abaixo");
            System.out.println("*****************************");
            System.out.println("1 - Mostrar dados");
            System.out.println("2 - Mostrar saldo");
            System.out.println("3 - Fazer depósito");
            System.out.println("4 - Realizar saque");
            System.out.println("5 - sair");
            System.out.println("**************************");

            escolhaUser = leitor.nextInt();

            switch (escolhaUser){
                case 1 -> getDados();
                case 2 -> getSaldo(saldo);
                case 3 -> saldo += setDeposito();
                case 4 -> saldo -= saque();
                case 5 -> estaRodando = false;
                default -> System.out.println("Escolha inválida");
            }


        }

    }

    static void getDados(){
        System.out.println("***************************");
        System.out.println("\nUsuário: " + nome);
        System.out.println("saldo: " + saldo);
        System.out.println("Tipo de conta: " + tipoConta);
        System.out.println("\n***************************");

    }

    static double setDeposito(){
        double quantia;

        System.out.println("digite a quantia a ser depositada");
        quantia = leitor.nextDouble();

        if(quantia <= 0){
            System.out.println("Erro no deposito, valor incompativel");
        } else {
            System.out.printf("quantia de: " + quantia + " depositada com sucesso");
            return quantia;
        }

        return quantia;
    }

    static void getSaldo(double saldo){
        System.out.println("************");
        System.out.printf("R$%.2f\n", saldo);
    }

    static double saque(){
        double quantia;
        System.out.println("Digite a quantia a ser retirada");
        quantia = leitor.nextDouble();

        if (quantia > saldo){
            System.out.println("Quantia insuficiente");
        } else if(quantia < 0){
            System.out.println("Valor não pode ser negativo");
        } else {
            System.out.println("quantia de: " + quantia + " retirada com sucesso!");
        }

        return quantia;
    }
}



