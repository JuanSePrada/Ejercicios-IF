import java.util.Scanner;

public class citasmedicas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Bienvenido a la Central de Citas Médicas");
        System.out.println("Hola, soy Juan Sebastián tu asistente virtual de Clinica Mil Dolores. Gracias por contactarte");
        System.out.println("Digite su numero de documento");
        String documento = sc.nextLine();
        System.out.println("Antes de iniciar ¿La gestion que necesitas realizar es para Maria Dolores?");


        System.out.println("Opción 1: Si");
        System.out.println("Opcion 2: No ");
        System.out.println("-------------");
        int opcion = sc.nextInt();
        if (opcion == 1) {
            System.out.println("Marca 1: Cita Medicina General");
            System.out.println("Marca 2: Citas Medicina Interna");
            System.out.println("Marca 3: Citas Psicología");
            System.out.println("Marca 4: Citas Neonatales");
            System.out.println("Marca 5: Citas Atención al Joven");

            int marca = sc.nextInt();

            System.out.println("Elije tu rango de hora");
            System.out.println("------------");
            System.out.println("De 1.00 a 1.15 pm");
            System.out.println("De 1.15 a 1.30 pm");
            System.out.println("De 1.30 a 1.45 pm");
            System.out.println("De 1.45 a 2.00 pm");
            double agendamiento = sc.nextDouble();

            double hora = agendamiento;

            switch (marca){
                case 1://elije tu horario
                    System.out.println("Agendamiento exitoso");
                    if (hora == 1.00){
                        System.out.println("Hora valida");
                    }else if (hora == 1.15 ){
                        System.out.println("Hora Valida");
                    }else if (hora == 1.30){
                        System.out.println("Hora valida");
                    }else if (hora == 1.45){
                        System.out.println("Hora valida");
                    }else if (hora == 2.00){
                        System.out.println("Hora válida");
                    }else {
                        System.out.println("Tiempo no disponible");

                    }
                    break;
                case 2: //elije tu horario
                    System.out.println("Agendamiento exitoso");
                    if (hora == 1.00){
                        System.out.println("Hora valida");
                    }else if (hora == 1.15){
                        System.out.println("Hora Valida");
                    }else if (hora == 1.30){
                        System.out.println("Hora valida");
                    }else if (hora == 1.45){
                        System.out.println("Hora válida");
                    }else if (hora == 2.00){
                        System.out.println("Hora valida");
                    }else {
                        System.out.println("Tiempo no disponible");

                    }
                    break;
                case 3 : // elije tu horario
                    System.out.println("Agendamiento exitoso");
                    if (hora == 1.00){
                        System.out.println("Hora valida");
                    }else if (hora == 1.15){
                        System.out.println("Hora valida");
                    }else if (hora == 1.30){
                        System.out.println("Hora valida");
                    }else if (hora == 1.45){
                        System.out.println("Hora válida");
                    }else if (hora == 2.00){
                        System.out.println("Hora valida");
                    }else {
                        System.out.println("Tiempo no disponible");

                    }
                    break;
                case 4 : //elije tu horario
                    System.out.println("Agendamiento exitoso");
                    if (hora == 1.00){
                        System.out.println("Hora valida");
                    }else if (hora == 1.15){
                        System.out.println("Hora válida");
                    }else if (hora == 1.30){
                        System.out.println("Hora valida");
                    }else if (hora == 1.45){
                        System.out.println("Hora valida");
                    }else if (hora == 2.00){
                        System.out.println("Hora valida");
                    }else {
                        System.out.println("Tiempo no disponible");

                    }
                    break;
                case 5 : //elije tu horario
                    System.out.println("Agendamiento exitoso");
                    if (hora == 1.00){
                        System.out.println("Hora válida");
                    }else if (hora == 1.15){
                        System.out.println("Hora válida");
                    }else if (hora == 1.30){
                        System.out.println("Hora valida");
                    }else if (hora == 1.45){
                        System.out.println("Hora valida");
                    }else if (hora == 2.00){
                        System.out.println("Hora válida");
                    }else {
                        System.out.println("Tiempo no disponible");

                    }
                    break;

            }
        }
        else {
            System.out.println("Su dolor no me importa");
        }
        sc.close();
    }
}
