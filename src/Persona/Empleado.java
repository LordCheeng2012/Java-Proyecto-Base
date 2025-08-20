package Persona;
public class Empleado extends Persona {
    private String codigo_empleado;
    private  String rol ;
    private double sueldo;



    public Empleado(int dni,String nombre, String sexo, int edad, double peso, double altura,String codigo, String rol, double sueldo)
    {
        super(dni,nombre, sexo, edad, peso, altura);//-> llamo al constructor
        this.rol = rol;
        this.sueldo = sueldo;
        this.codigo_empleado = codigo;

    }

    public void viewInfo(){
        super.viewInfo();
        System.out.println("INFO---(Empleado)");
        System.out.println("La Persona : "+getNombre()+" es de tipo Empleado,sus datos son : ");
       System.out.println("Codigo Empleado : " + getCodigo_empleado());
       System.out.println("Rol : " + getRol());
       System.out.println("Sueldo : "+getSueldo());
    }

    public double getSalarioAnual(){
        return getSueldo() *12;
    }


    public String getCodigo_empleado() {
        return codigo_empleado;
    }

    public void setCodigo_empleado(String codigo_empleado) {
        this.codigo_empleado = codigo_empleado;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }


}
