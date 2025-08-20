package Persona;
public class Cliente extends  Persona {

    private String Type_Descuento;

    public String getType_Descuento() {
        return Type_Descuento;
    }

    public void setType_Descuento(String type_Descuento) {
        Type_Descuento = type_Descuento;
    }

    public Cliente(int dni, String nombre, String sexo, int edad, double peso, double altura, String type) {
        super(dni, nombre, sexo, edad, peso, altura);
        this.Type_Descuento = type;

    }
    public void viewInfo() {
        super.viewInfo();
        System.out.println("INFO----(Cliente)");
        System.out.println("La persona : "+getNombre() + " es de tipo Cliente,sus datos son:");
        System.out.println("Tipo de descuento : " + getType_Descuento());
    }

   public double GetTypeCLient(){
        if (getType_Descuento().toUpperCase().equals("VIP")){
            System.out.println("El cliente es VIP y aplicara el descuento del 15%");
            return 0.15;
        }else {
            System.out.println("El cliente es Regular y aplicara el descuento del 5%");
            return 0.05;
        }
   }




}




