import java.util.Scanner;
public class ejercicio18 {
    public static void main(String[] args) {
        Scanner leerDatos = new Scanner(System.in);
        System.out.println("¿Cuantos libros tienes pendientes por entregar?");
        int pendiente = leerDatos.nextInt();
        if (pendiente > 0){
            System.out.println("denegar prestamo");
        }else{
            System.out.println("publicar normalmente");
        }
    }    
}
