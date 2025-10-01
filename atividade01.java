//Artur Gabriel, Dercley, Lucas Gusmão, Maria Luma, Nayra Ketlyn e Will Guilherme
//Turma: 2CTI Vespertino
package Atividade;

import java.util.Scanner;

    public class atividade01 {
	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
    int n;
    do{
        System.out.print("\n** Digite número de termos da sequencia de Fibonacci (N): ");
        n = scanner.nextInt();
        if (n <= 0) {
            System.out.println("\n  O número digitado tem que ser maior que zero. Por favor, digite outro número.");
        }
    }while(n <= 0);
    System.out.print("  Série de fibonacci: ");
    if (n == 1) {
        System.out.println("1");
    } else if (n >= 2) {
        System.out.print("1, 1");
        if (n > 2) {
            int anterior = 1;
            int atual = 1;
            int proximo;
            for (int i = 3; i <= n; i++) {
                proximo = anterior + atual;
                System.out.print(", " + proximo);
                anterior = atual;
                atual = proximo;
            }
            System.out.println();
            scanner.close();
        }
    }
    

}
}