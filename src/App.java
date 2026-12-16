import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scan = new Scanner(System.in);
        Rover rover = new Rover(0, 0);
        Mapa mapa = new Mapa(rover, 8);

        do {
            try {
                System.out.println(mapa);
                menu();
                int opcion = scan.nextInt();
                switch(opcion) {
                    case 1 -> {
                        mapa.avanzarRover();
                    }
                    case 2 -> {
                        rover.girarIzquierda();
                    }
                    case 3 -> {
                        rover.girarDerecha();
                    }
                    default -> {
                        System.out.println("Opción incorrecta");
                    }
                }
            } catch(Exception ex) {
                System.out.println("Opción incorrecta");
                scan.nextLine();
            }


        } while(rover.tieneBateria() && mapa.piezasColocadas());
        scan.close();
    }

    private static void menu() {
        System.out.println("1. Avanzar");
        System.out.println("2. Girar izquierda");
        System.out.println("3. Girar derecha");
       System.out.print("Elige una opción: ");
    }
}
