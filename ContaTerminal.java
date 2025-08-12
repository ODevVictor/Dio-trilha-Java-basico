import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class ContaTerminal {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        int numeroConta = 0;
        String agencia;
        String nomeCliente;
        double saldo = 0.0;
        boolean entradaValida = false;

        do {
            System.out.println("Por favor, digite o número da sua conta (4 dígitos): ");
            try {
                numeroConta = scanner.nextInt();
                
                if (numeroConta >= 1000 && numeroConta <= 9999) {
                    entradaValida = true;
                } else {
                    System.out.println("Número da conta inválido. Por favor, insira exatamente 4 dígitos.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Por favor, insira um número inteiro.");
                scanner.nextLine(); 
            }
        } while (!entradaValida);

        scanner.nextLine(); 

        System.out.println("Por favor, digite o número da sua agência (ex:123-4): ");
        agencia = scanner.nextLine();

        System.out.println("Por favor, digite seu nome completo: ");
        nomeCliente = scanner.nextLine();

        
        entradaValida = false;
        do {
            System.out.println("Por favor, insira o saldo que você possui: ");
            try {
                saldo = scanner.nextDouble();
                entradaValida = true;
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Por favor, insira um número decimal.");
                scanner.nextLine();
            }
        } while (!entradaValida);
        System.out.println("Olá " + nomeCliente + ", obrigado por criar uma conta em nosso banco.");
        System.out.println("Sua agência é " + agencia + ", conta " + numeroConta + " e seu saldo " + saldo + " já está disponível para saque.");
        scanner.close();
    }
}
