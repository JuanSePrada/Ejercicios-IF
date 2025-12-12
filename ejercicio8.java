import java.util.Scanner;

public class ejercicio8 {
    public static void main(String[] args) {
        Scanner leerDatos = new Scanner(System.in);
        System.out.println("Temperatura en ºC ");
        int temp = leerDatos.nextInt();
        if (temp < 10){
            System.out.println("Frío");
        }else if (temp <= 25){
            System.out.println("Agradable");
        }else if (temp >= 25){
            System.out.println("Caluroso");
        }
    }    
}
