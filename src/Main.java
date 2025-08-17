import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numero;
        long fatorial = 1;

        System.out.print("Digite um número inteiro para calcular o fatorial: ");
        numero = scanner.nextInt();

        System.out.print(numero + "! = ");

        for (int i = numero; i >= 1; i--) {
            fatorial *= i;
            System.out.print(i);
            if (i > 1) System.out.print(" x ");
        }

        System.out.println(" = " + fatorial);
    }
}
