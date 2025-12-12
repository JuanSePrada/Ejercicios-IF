import java.util.Scanner;
public class ejercicio17 {
    public static void main(String[] args) {
        Scanner leerDatos = new Scanner(System.in);
        System.out.println("¿Qué porcentaje de bateria tienes?");
        int bateria = leerDatos.nextInt();
        if (bateria < 20){
            System.out.println("cargar");
        }else {
            System.out.println("Bateria suficiente");
        }
            
        
    }    
}
