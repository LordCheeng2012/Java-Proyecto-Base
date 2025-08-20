import Persona.Persona;
import Persona.Empleado;
import  Persona.Cliente;

public class TestGestion {

    public static void main(String[] args) {

       Persona[] personas = {
           new Cliente(123589,"Maria","Mujer",25,60,1.60,"vip"),
               new Cliente(456789,"Susana","Mujer",25,60,1.60,"REGULAR"),
               new Empleado(1234567,"Moises","Hombre",20,70,1.70,"EMP123","QA",1200)
       };
       //Polimorfismo: es la creacion de objetos de una clase principal como objetos de subclase,
        //donde vamos a poder acceder al estado actual de la subclase llamado desde el padre
        //a traves de metodos sobrescritos.
        //instance of : valida que el objeto pasado como argumento fue instanciado o creado desde una clase especifica
        for (Persona persona : personas){
            //persona.viewInfo();
//            if (persona instanceof  Cliente){
//                System.out.println("Esta persona es Cliente su nombres es : " + persona.getNombre());
//                System.out.println("Tipo de Cliente es : " + ((Cliente) persona).getType_Descuento());
//            }
           if (persona instanceof Empleado){
                System.out.println("Esta persona es Empleado su nombre es : "+ persona.getNombre());
                System.out.println("Su Codigo de empleado es : " + ((Empleado) persona).getCodigo_empleado() );
            }

        }





    }

}
