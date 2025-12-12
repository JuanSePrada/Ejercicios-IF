import java.util.Scanner;

public class ejercicio15 {
    public static void main(String[] args) {
        Scanner leerDatos = new Scanner(System.in);
        String alias = "@";
        System.out.println("¿cual es tu alias?");
        String data = leerDatos.nextLine();
        if (alias.equalsIgnoreCase("@")){
            System.out.println("Aceptado");
        }else{
            System.out.println("Indicar el motivo");
        }
        
        
        
    
    }    
}
