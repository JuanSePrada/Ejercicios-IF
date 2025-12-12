import java.util.Scanner;

public class ejercicio14 {
    public static void main(String[] args) {
        Scanner leerDatos = new Scanner(System.in);
        String clima = "nublado";
        if (clima.equalsIgnoreCase("lluvioso")){
            System.out.println("LLevar paraguas");
        }else if (clima.equalsIgnoreCase("soleado")){
            System.out.println("bloqueador");

        }else if (clima.equalsIgnoreCase("nublado")){
            System.out.println("chaqueta ligera");
        }
        
        

        

    }    
}        
