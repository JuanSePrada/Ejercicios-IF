import java.util.Scanner;
public class ejercicio20 {
    public static void main(String[] args) {
        Scanner leerDatos = new Scanner(System.in);
        System.out.println("Es de noche true/false");
        boolean noche = leerDatos.nextBoolean();
        System.out.println("puerta abierta true/false");
        boolean puerta = leerDatos.nextBoolean();
        if (noche == true && puerta == true){
            System.out.println("Asegura la puerta");
        }else{
            System.out.println("Todo en orden");
        }
    }    
}
