import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner leerDatos = new Scanner(System.in);
        System.out.println("que hora es");
        int h = leerDatos.nextInt();
        if( h >= 6 && h <  12 ){
            System.out.println("Buenos días");
        }else if (h >= 12 && h < 18){
            System.out.println("Buenas tardes");

        }else if (h >=18 && h <=23 || h < 6){
            System.out.println("Buenas noches");

        }else{
            System.out.println("hora no valida");
        }

    }
}