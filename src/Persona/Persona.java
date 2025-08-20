package Persona;

public class Persona {

    public static String color_de_ojos = "negro";
    private  String nombre;
    private  String sexo;
    private int edad;
    private double peso;
    private  double altura;
    private int dni ;


    public Persona(int dni,String nombre,String sexo,int edad,double peso,double altura){
       // System.out.println("Creando el objeto Persona");
        setDni(dni);
        setNombre(nombre);
        setEdad(edad);
        setSexo(sexo);
        setAltura(altura);
        setPeso(peso);
        //valido
        //System.out.println("Se creo el objeto");
    }
   public void viewInfo(){

        System.out.println("INFO---(Persona)");
        System.out.println("Name:" + getNombre());
        System.out.println("Dni:" + getDni());
        System.out.println("Sexo: "+getSexo());
    }


    public static void HolaObjectoSinInstanciar(){
        System.out.println("Hola soy un metodo llamado o ejecutado sin instanciarse");
    }

    public static String getColor_de_ojos() {
        return color_de_ojos;
    }

    public static void setColor_de_ojos(String color_de_ojos) {
        Persona.color_de_ojos = color_de_ojos;
    }

    public int getDni() {
        return dni;
    }

    public void setDni(int dni) {
        this.dni = dni;
    }

    public int CalcularImc(){
        double imc = peso/altura * altura;
        // true and true = true
        // false and true = false
        //false and false = true
        if (imc < 20){
            return  -1;
        } else if (imc >= 20 && imc <=25) {
            return 0;
        }else {
            return 1;
        }
        }
        public boolean esMayorEdad(){
            System.out.println("edad : " + edad);
        if (edad >= 18){
            System.out.println("La persona es mayor de edad");
            return true;
        }else {
            return false;
        }
        }
        //or - > uno de ellos es true : la validacion es correcta
        //or -> ambas aexpresiones son true
        public boolean esGeneroValido(){
        if (getSexo().equals("Hombre") || sexo.equals("Mujer")){
            System.out.println("Genero Valido");
            return true;
        }else {
            System.out.println("Genero no valido");
            return false;
        }
        }


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }
}
