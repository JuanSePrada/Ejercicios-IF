import java.util.Scanner;
public class lavadora {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Bienvenido a su servicio de lavamos pero no centrifugamos");
        System.out.println("A continuación te presentamos nuestro servicio de alquiler de lavadoras por hora");
        System.out.println("Elije el tamaño de lavadora de tu preferencia");
        System.out.println("Opción 1 : Lavadora estandar");
        System.out.println("Opción 2 : Lavadora Grande");
        System.out.println("Opción 3 : Lavadora industrial");

        int opcion = sc.nextInt();


        //El cliente conoce valor de alquiler por intervalos de hora

        System.out.println("------------------");
        System.out.println("¿Cuantas horas requieres de alquiler?");
        int valor = sc.nextInt();
        int valorhora = 0;

        switch (opcion) {
            case 1: //lavadora estandar
                if (valor <= 3) {
                    valorhora = 5000;
                } else if (valor > 3) {
                    valorhora = 4000;
                } else {
                    System.out.println("tiempo de alquiler no estimado para este equipo");

                }
                break;
            case 2:// lavadora grande
                if (valor <= 3) {
                    valorhora = 7000;
                } else if (valor > 3) {
                    valorhora = 6000;
                } else {
                    System.out.println("tiempo de alquiler no estimado para este equipo");

                }
                break;
            case 3:// lavadora industrial
                if (valor <= 3) {
                    valorhora = 10000;
                } else if (valor > 3) {
                    valorhora = 8000;
                } else {
                    System.out.println("tiempo de alquiler no estimado para este equipo");
                }
                break;

            default:
                System.out.println("no valida");
                    return;
        }
        int total = valorhora * valor;

        System.out.println("-------------------");
        System.out.println("Opcion: "+ opcion);
        System.out.println("valor: " + valor);
        System.out.println("valor por hora: $" + valorhora);
        System.out.println("total: $" + total);

        System.out.println("--------------------");
    }

}