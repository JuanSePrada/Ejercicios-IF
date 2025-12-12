import java.util.Scanner;

public class ejercicio11 {
        public static void main(String[] args) {
        Scanner leerDatos = new Scanner(System.in);
        System.out.println("¿Cuál es tu edad?");
        int edad = leerDatos.nextInt();
        System.out.println("¿Cuantas boletas adquiriste para el evento?");
        int cupo = leerDatos.nextInt();
        if (edad >= 18 && cupo > 0){
            System.out.println("Bienvenido al evento, puedes ingresar");
        }else{
            System.out.println("No cumples con los requisitos de ingreso");
        }

    }    
}   
