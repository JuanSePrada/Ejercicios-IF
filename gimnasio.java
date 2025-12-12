import java.util.Scanner;
public class gimnasio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Bienvenido a su Gimnasio Perro Flaco");
        System.out.println("Elije uno de nuestros planes");
        System.out.println("Plan 1: Plan Básico");
        System.out.println("Plan 2: Plan Intermedio");
        System.out.println("Plan 3: Plan Premium");
        int plan = sc.nextInt();

        System.out.println("-----------------");
        System.out.println("¿Por cuánto tiempo quieres adquirir tu suscripción?");
        int tiempo = sc.nextInt();
        int suscrito = 0;

        switch (plan) {
            case 1 : // plan básico
                if (tiempo == 1){
                    suscrito = 30000;
                }else if (tiempo <= 3) {
                    suscrito = 80000;
                }else if ( tiempo >= 6){
                    suscrito = 150000;
                }else {
                    System.out.println("Tu presupuesto es muy básico");
                }
                break;
            case 2 : // plan intermedio
                if (tiempo == 1){
                    suscrito = 40000;
                }else if (tiempo <= 3){
                    suscrito = 110000;
                }else if (tiempo >= 6){
                    suscrito = 200000;
                }else {
                    System.out.println("Tu presupuesto no es tan intermedio");
                }
                break;

            case 3 : // plan premium
                if (tiempo == 1){
                    suscrito = 60000;
                }else if (tiempo <= 3) {
                    suscrito = 160000;
                }else if (tiempo >= 6) {
                    suscrito = 280000;
                }else {
                    System.out.println("No eres tan Premium");
                }
                break;
            default:
                System.out.println("no valida");
                return;


        }


        System.out.println("-----------------");
        System.out.println("Plan: "+ plan);
        System.out.println("suscrito: "+ suscrito);
        System.out.println("tiempo: "+ tiempo);



        System.out.println("-----------------");



    }

}

