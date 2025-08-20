package Account;
import java.util.Scanner;

public class Account {

    //Ejercicio practico 1
    // Clase que representa una cuenta bancaria
    private String headline;
    private double Balance;

    public Account(String headline, double Balance) {
        this.headline = headline;
        this.Balance = Balance;
    }
    public void viewInfoAccount(){
        System.out.println("____Detalles de la Cuenta________");
        System.out.println("Titular : " + getHeadline());
        System.out.println("Saldo :" + getBalance());
    }

    public String getHeadline() {
        return headline;
    }
    public void setHeadline(String headline) {
        this.headline = headline;
    }
    public double getBalance(){
        return this.Balance;
    }
    public void setBalance(double newBalance){
        if (newBalance <= 0){
            System.out.println("Su deposito  ingresado es menor a 0");
        }else {
            System.out.println("Saldo registrado correctamente");
            this.Balance += newBalance;
            System.out.println("Su nuevo saldo ingresado es : " + Balance);
        }
    }
    public double retreatBalance(int requestBalance){

        if (requestBalance >= this.getBalance()){
            Scanner sc =  new Scanner(System.in);
            System.out.println("¿Realmente deseas retirar todo su saldo?");
            System.out.println("Confirme la operacion indicando [si] => para confirmar o [no] =>" +
                    " para cancelar la operacion");
            String response = sc.nextLine();
            boolean isConfirm = (response.equals("si"))? true: false;
            if (isConfirm){
                requestBalance = (int) getBalance();
                Balance -= requestBalance;
                System.out.println("Se retiro su saldo : el monto actual es :" + getBalance());
            }else {
                System.out.println("¡Se cancelo la operacion.!");
                requestBalance = 0;
                sc.close();
            }

        }else {
            System.out.println("Retiro Autorizado.... ");
            Balance -= requestBalance;
            System.out.println("Su saldo actual es : "+ getBalance()+ "soles");
        }
        return requestBalance;
    }




}
