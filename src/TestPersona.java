import Persona.Persona;

import java.util.Scanner;

public class TestPersona {

    public static void main(String[] args) {
        System.out.println("Test-Clase Persona");
        Scanner sc = new Scanner(System.in);
        System.out.println("Hola ingresa por favor");
        System.out.println(" Tu Nombre :");
        String nombre = sc.nextLine();
        System.out.println("Tu Sexo:" );
        String sexo = sc.nextLine();
        System.out.println("Tu edad :");
        int edad = sc.nextInt();
        sc.nextLine();
        System.out.println("Tu peso");
        double peso = sc.nextDouble();
        System.out.println("Tu altura");
        double altura = sc.nextDouble();
        Persona persona = new Persona(12345,nombre,sexo,edad,peso,altura);
        if(persona.esMayorEdad()){

            System.out.println("Mayor de edad");
        }else {
            System.out.println("Menor de edad");
        }


    }


}
