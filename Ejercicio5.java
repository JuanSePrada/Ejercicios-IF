import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner leerDatos = new Scanner(System.in);
        System.out.println("¿Tiene membresia Premium? true/false");
        boolean premium = leerDatos.nextBoolean();
        System.out.println("De cuanto fue la compra?");
        double monto = leerDatos.nextDouble();
        if (premium == true || monto  >= 50.0){
            System.out.println("No paga envío");
        }else{
            System.out.println("Paga envio");
        }



    }
}
