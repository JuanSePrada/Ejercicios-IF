import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner leerDatos = new Scanner(System.in);
        System.out.println("ingresa un numero entero");
        int numero = leerDatos.nextInt();
        if (numero % 2 == 0){
            System.out.println("el numero es par");

        }
        else{
            System.out.println("el numero es impar");

        }
    }
}
