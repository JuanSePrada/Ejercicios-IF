import java.util.Scanner;

public class ejercicio9 {
    public static void main(String[] args) {
        Scanner leerDatos = new Scanner(System.in);
        System.out.println("¿tienes licencia? true/false");
        boolean lic = leerDatos.nextBoolean();
        System.out.println("¿Está vigente true/false");
        boolean vig = leerDatos.nextBoolean();
        System.out.println("Cumple categoria true/false");
        boolean cumple = leerDatos.nextBoolean();
        if (lic == true && vig == true && cumple == true){
            System.out.println("Puede aplicar a la vacante");
        }else{
            System.out.println("No puede aplicar a la vacante");
        }
    }    
}
