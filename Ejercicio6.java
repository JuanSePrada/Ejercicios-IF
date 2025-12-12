import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) {
        Scanner leerDatos = new Scanner(System.in);
        System.out.println("Ingresa la clave");
        String clave = leerDatos.nextLine();
        System.out.println("Confirma la clave");
        String confirmacion = leerDatos.nextLine();
        if (clave.equals(confirmacion)) {
            System.out.println("acceso concedido");
        } else {
            System.out.println("acceso denegado");

        }
    }
}
