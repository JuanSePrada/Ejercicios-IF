import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner leerDatos = new Scanner(System.in);
        System.out.println("¿Cuál es tu edad?");
        int edad = leerDatos.nextInt();

        if (edad >= 13){
            System.out.println("Puedes entrar a la pelicula mayores de 13.");
        }else {
            System.out.println("No puedes entrar; elige una apta par tu edad");
        }


    }
}
