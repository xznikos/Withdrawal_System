package application;

import models.entities.Account;
import models.exceptions.MainException;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    static void main() {
        Locale.setDefault(Locale.US);
        try (Scanner sc = new Scanner(System.in)){

            /*
            Um saque não pode ocorrer ou se não houver saldo
            ou se o valor do saque for superior ao limite
            de saque da conta.
             */

            try {
                System.out.println("Informe os dados da conta");
                System.out.print("Número: ");
                int number = sc.nextInt();

                sc.nextLine();
                System.out.print("Usuário: ");
                String name = sc.nextLine();

                System.out.print("Saldo inicial: ");
                double saldo = sc.nextDouble();

                System.out.print("Limite de saque: ");
                double limiteSaque = sc.nextDouble();

                Account acc = new Account(number, name, saldo, limiteSaque);

                System.out.println();
                System.out.print("Informe um valor para saque: ");
                double valor = sc.nextDouble();

                acc.saque(valor);
                System.out.println(acc);

            }
            catch (MainException e) {
                System.out.println(e.getMessage());
            }

        }
    }
}
