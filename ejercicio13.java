import java.util.Scanner;
import jdk.jshell.spi.ExecutionControl;

public class ejercicio13 {
    public static void main(String[] args) {
        Scanner leerDatos = new Scanner(System.in);
        String clave = "1234";
        System.out.println("Ingresa tu clave");
        String claveingresada = leerDatos.nextLine();
        System.out.println("Confirma tu clave");
        String claveconfirmada = leerDatos.nextLine();

        if (claveingresada.equals(claveconfirmada)){
            System.out.println("Puedes ingresar");

        }else{
            System.out.println("Vuelve a intentar");
        }
        
    }    
    
}

            
    

    
