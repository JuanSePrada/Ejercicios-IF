import java.util.Scanner;

public class ejercicio12 {
    public static void main(String[] args) {
        Scanner leerDatos = new Scanner(System.in);
        System.out.println("¿Cuantos años tienes?");
        int edad = leerDatos.nextInt();
        System.out.println("¿Tienes boleta de ingreso?");
        int cupo = leerDatos.nextInt();
        if (edad >= 18 && cupo > 0){
            System.out.println("Puedes ingresar");
        }else {
            System.out.println("A dormir se dijo");
        }

        }
    }    

