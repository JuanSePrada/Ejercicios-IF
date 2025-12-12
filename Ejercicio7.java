import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args) {
        Scanner leerDatos = new Scanner(System.in);
        System.out.println("¿Cuál es tu edad?");
        int edad = leerDatos.nextInt();
        if (edad >=16){
            System.out.println("¿Aprobo examen teorico? true/false");
            boolean aprobo = leerDatos.nextBoolean();
            if (aprobo == true){
                System.out.println("Licencia Habilitada");
            }else {
                System.out.println("No pasó el examen");
            }
        }else{
        System.out.println("No cumple con los requisitos");

    }
}}

