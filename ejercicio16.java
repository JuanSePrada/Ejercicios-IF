import java.util.Scanner;
public class ejercicio16 {
    public static void main(String[] args) {
        Scanner leerDatos = new Scanner(System.in);
        System.out.println("¿traes mascota?true/false");
        boolean mascota = leerDatos.nextBoolean();
        System.out.println("¿Tu mascota es un perro?true/false");
        boolean raza = leerDatos.nextBoolean();
        if (mascota == true && raza == true){
            System.out.println("Hay parque canino disponible");
        
        } else{
            System.out.println("Bienvenido (zona común)");

        }
            
        
        
        
    }
}
        

        
        

        
            
        
        


        
