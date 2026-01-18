import java.util.Locale;
import java.util.Scanner;

public class ContaBancaria {
    public static void main(String[] args) throws Exception {
        
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        System.out.println("Digite seu nome: ");
        String nomeCliente = scanner.nextLine();
        System.out.println("Digite sua agencia: ");
        String agencia = scanner.nextLine();
        System.out.println("Digite seu numero: ");
        Integer numero = scanner.nextInt();
        System.out.println("Insira o valor do primeiro deposito: ");
        Double saldo = scanner.nextDouble();

        System.out.println("Olá Sr(a) "+nomeCliente+" obrigado por criar uma conta em nosso banco, sua agência é "+ agencia +" conta "+ numero + " e o seu saldo "+saldo +" já esta disponível para saque");
       
        scanner.close();
    }
}
