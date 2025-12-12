import java.util.Scanner;

public class ejercicio10 {
    public static void main(String[] args) {
        Scanner leerDatos = new Scanner(System.in);
        String color = "verde"; 
        if (color.equalsIgnoreCase("rojo")){
            System.out.println("Detente");
        }else if (color.equalsIgnoreCase("amarillo")){
            System.out.println("Precaución");
        }else if (color.equalsIgnoreCase("verde")){
            System.out.println("Avanzar");
        }else{
            System.out.println("color no reconocido");
        }
    }    
}
