package Account;

import java.util.Scanner;

public class Account_2 {

    //float : valores decimales
    // int : valores enteros
    //Double : almacena valores enteros y valores decimales

   private double saldo;
   private String titular;

   public Account_2(String titular, double saldo) {
       this.titular = titular;
       this.saldo = saldo;
   }

   public void DepositoSaldo(double requestSaldo ){
      if (requestSaldo > 0){
          saldo += requestSaldo;
          System.out.println("Su deposito fue realizado correctamente");
          System.out.println("Estado de su cuenta : " + getSaldo());
      }else{
          System.out.println("El monto ingresado debe ser mayor a 0");
      }

   }

   public double RetiroSaldo(double retiro_saldo){
        if (this.getSaldo() <= retiro_saldo){
            Scanner sc = new Scanner(System.in);
            System.out.println("¿Realmente deseas retirar todo tu saldo? confirma operacion con un [si] confirmar o [no] para cancelar");
            String confirm = sc.nextLine();
            if (confirm.equals("si")){
                retiro_saldo = getSaldo();
                setSaldo(0);
                System.out.println("Se ha retirado todo el saldo disponible que se tiene : "+ getSaldo());
                sc.close();
                return retiro_saldo;
            }else {
                System.out.println("Se cancelo la operacion -");
                return 0;
            }


        }else{
            setSaldo(this.saldo - retiro_saldo);
            System.out.println("Se ha retirado el saldo solicitado : " + retiro_saldo);
            System.out.println("Tu saldo actual es : " + getSaldo());
            return retiro_saldo;
        }

   }


   public void viewInfo(){
       System.out.println("Hola : " + titular );
       System.out.println("Se creo tu cuenta ");
       System.out.println("Con el saldo de : " + saldo);
   }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }
}
