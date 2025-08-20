import Animal.Perro;

import java.lang.String;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
            Perro perro_1 = new Perro();
//        Perro perro_2 = new Perro("Max","Pitbul",0,"Negro");
//        Perro perro_3 = new Perro("Luna","Labrador");
//        System.out.println("\n");
//        perro_1.viewDogDetails();
//        System.out.println("\n");
//        perro_2.viewDogDetails();
//        System.out.println("\n");
//        perro_3.viewDogDetails();
//
//        String nombre = perro_1.getNombre();
//        System.out.println("El nombre del perro 1 es: " + nombre);

        if (perro_1.isVacunate()){
            System.out.println(" "+perro_1.getNombre()+" esta vacunado");
        }else {
            System.out.println( perro_1.getNombre() + " no esta vacunado,procedemos a vacunar al perro");
            perro_1.setVacunate(true);
            System.out.println( perro_1.getNombre()+" ahora esta vacunado");
        }

        if (perro_1.isVacunate()){
            System.out.println("El perro " + perro_1.getNombre() + " esta vacunado");
        } else {
            System.out.println("El perro " + perro_1.getNombre() + " no esta vacunado");
        }


    }


}