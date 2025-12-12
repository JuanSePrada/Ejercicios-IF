import java.util.Scanner;

public class rifa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Fundación Mi Boleta Triste");
        System.out.println("Apoyanos con una boleta o lo que nazca del corazón");
        System.out.println("----------------");
        System.out.println("Tres tipos de boletas");
        System.out.println("boleta 1: Boleta Plata");
        System.out.println("boleta 2: Boleta Oro");
        System.out.println("boleta 3: Boleta Diamante");
        int boleta = sc.nextInt();

        System.out.println("¿Cuantas boletas desea comprar?");
        int cantidad = sc.nextInt();
        int promocion = 0;

        switch (boleta) {
            case 1 : //boleta plata
                if (cantidad <= 5){
                    promocion = 5000;
                }else if (cantidad >=6){
                    promocion = 4500;
                }else {
                    System.out.println("Apoyennos un poquito");
                }
                break;
            case 2 : // boleta oro
                if (cantidad <= 3){
                    promocion = 10000;
                }else if (cantidad >= 4){
                    promocion = 9000;
                }else {
                    System.out.println("aproveche la promocion");
                }
                break;
            case 3 :// boleta diamante
                if (cantidad <= 2 ){
                    promocion = 20000;
                }else if (cantidad >= 3){
                    promocion = 18000;
                }
            default:
                System.out.println("opcion no valida");
                return;

        }

        int unitario = promocion / cantidad;
        int total = promocion;
        System.out.println("------------------");
        System.out.println("boleta: " + boleta);
        System.out.println("promocion: "+ promocion);
        System.out.println("Total: "+ total);
    }
}