
package Animal;


public class Perro {
    //Definimos propiedades de la clase perro
    private String nombre;
    private String raza;
    private int edad;
    private boolean isVacunate;
    private String color;
    public  int numero_patas = 4;

    public Perro(){
        //Constructor por defecto
        this.nombre = "Bobby";
        this.raza = "Pequines";
        this.edad = 0;
        this.color = "Sin color";
        this.isVacunate = false; // Por defecto no esta vacunado
    }

    public Perro(String nombre, String raza, int edad, String color) {
        //Constructor con parametros
        this.nombre = nombre;
        this.raza = raza;
        this.edad = edad;
        this.color = color;
    }
    public Perro(String nombre, String raza) {
        //Constructor con parametros
        this.nombre = nombre;
        this.raza = raza;
        this.edad = 0; // Asignamos un valor por defecto
        this.color = "Sin color"; // Asignamos un valor por defecto
    }


    public String getNombre() {
        return nombre;
    }

    //GET -> usa la nomenclatura get para obtener informacion de algo en esa clase

    //SET - > establecer un valor a las propidades de ese objeto

    //IS_Nombre -> Establece si el metodo es true o false

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getNumero_patas() {
        return numero_patas;
    }

    public void setNumero_patas(int numero_patas) {
        this.numero_patas = numero_patas;
    }

    public boolean isVacunate(){
        return isVacunate;
    }

    public void setVacunate(boolean isVacunate){
        this.isVacunate = isVacunate;
    }



    //Getters - >  Permiten acceder a las propiedades de la clase
    //void -> No retorna
    public void viewDogDetails(){
        //aqui estara todo el codigo que encapsula al metodo GetNombre
        System.out.println("El nombre del perro es: " + this.nombre);
        System.out.println("La raza del perro es: " + this.raza);
        System.out.println("El color del perro es: " + this.color);

    }







}
