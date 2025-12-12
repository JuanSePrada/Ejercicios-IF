import java.util.Scanner;
public class suscripcionrevistas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== SUSCRIPCIÓN A REVISTAS ===");
        System.out.println("Revistas disponibles:");
        System.out.println("1. Ciencia Hoy");
        System.out.println("2. Deporte Total");
        System.out.println("3. Moda y Estilo");
        System.out.println("-------------------------------");
        System.out.print("Seleccione una revista (1-3): ");
        int opcion = sc.nextInt();

        System.out.println("\nTiempos de suscripción disponibles:");
        System.out.println("3 meses");
        System.out.println("6 meses");
        System.out.println("12 meses");
        System.out.print("Ingrese tiempo de suscripción en meses (3, 6 o 12): ");
        int meses = sc.nextInt();

        double costo = 0;
        boolean datosValidos = true;

        switch (opcion) {
            case 1: // Ciencia Hoy
                System.out.println("\nHa elegido: Ciencia Hoy");
                if (meses == 3) {
                    costo = 15000;
                } else if (meses == 6) {
                    costo = 28000;
                } else if (meses == 12) {
                    costo = 50000;
                } else {
                    System.out.println("Tiempo de suscripción no válido para esta revista.");
                    datosValidos = false;
                }
                break;

            case 2: // Deporte Total
                System.out.println("\nHa elegido: Deporte Total");
                if (meses == 3) {
                    costo = 12000;
                } else if (meses == 6) {
                    costo = 22000;
                } else if (meses == 12) {
                    costo = 42000;
                } else {
                    System.out.println("Tiempo de suscripción no válido para esta revista.");
                    datosValidos = false;
                }
                break;

            case 3: // Moda y Estilo
                System.out.println("\nHa elegido: Moda y Estilo");
                if (meses == 3) {
                    costo = 10000;
                } else if (meses == 6) {
                    costo = 18000;
                } else if (meses == 12) {
                    costo = 34000;
                } else {
                    System.out.println("Tiempo de suscripción no válido para esta revista.");
                    datosValidos = false;
                }
                break;

            default:
                System.out.println("\nOpción de revista no válida.");
                datosValidos = false;
        }

        if (datosValidos) {
            System.out.println("\nResumen de la suscripción:");
            System.out.println("Revista # " + opcion);
            System.out.println("Tiempo: " + meses + " meses");
            System.out.println("Costo total: $" + costo);
        }

        sc.close();
    }
}

