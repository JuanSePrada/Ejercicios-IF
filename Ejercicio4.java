import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner leerDatos = new Scanner(System.in);
        System.out.println("¿Eres VIP? (true/false)");
        boolean vip = leerDatos.nextBoolean();
        System.out.println("¿Tienes cupón? true/false");
        boolean cupon = leerDatos.nextBoolean();
        if (vip == true || cupon == true){
            System.out.println("se aplica descuento");
        }else{
            System.out.println("Precio regular");
        }

    }
}
