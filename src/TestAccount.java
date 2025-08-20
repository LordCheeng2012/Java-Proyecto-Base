import Account.Account_2;

import java.util.Scanner;

public class TestAccount
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ejercicio 1 : ");

        System.out.println(" Ingresa tu nombre ");
        String tiular = sc.nextLine();
        //guardar como cadena la entrada del usuario
        System.out.println(" Ingresa tu saldo :");
        //guarda como valor decimal o entero
        double saldo = sc.nextDouble();
        Account_2 cuenta = new Account_2(tiular,saldo);
        cuenta.viewInfo();
    //Depositar saldo ---
        System.out.println("Ingrese el monto a depositar");
        double new_saldo = sc.nextDouble();
        cuenta.DepositoSaldo(new_saldo);
        System.out.println("Retirar Saldo ----");
        System.out.println("Indica tu monto a retirar, actualmente tienes :  "+ cuenta.getSaldo());
        double retiro = sc.nextDouble();
        cuenta.RetiroSaldo(retiro);




    }



}
