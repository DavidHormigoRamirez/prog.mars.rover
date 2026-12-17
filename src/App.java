import exception.BateriaAgotadaException;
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
                        if (mapa.puedeAvanzar()) {
                            mapa.avanzarRover();
                        }
                        else {
                            System.out.println("No se puede avanzar");
                        }
                    }
                    case 2 -> {
                        rover.girarIzquierda();
                    }
                    case 3 -> {
                        rover.girarDerecha();
                    }
                    case 4 -> {
                        mapa.soltarPieza();
                    }
                    default -> {
                        System.out.println("Opción incorrecta");
                    }
                }
            } 
            catch(BateriaAgotadaException ex) {
                System.out.println("Se ha quedada bateria");

            }
            catch(Exception ex) {
                System.out.println("Opción incorrecta");
                scan.nextLine();
            }


        } while(rover.tieneBateria() && !mapa.piezasColocadas());
        System.out.println();
        if (mapa.piezasColocadas()) {

            System.out.println("Enhorabuena, la nave ha sido reparada!\nDe vuelta a casa!");
        }
        else {
            System.out.println("Te has quedado sin bateria");
            
        }
        System.out.println(mapa);
        scan.close();
    }

    private static void menu() {
        System.out.println("1. Avanzar");
        System.out.println("2. Girar izquierda");
        System.out.println("3. Girar derecha");
        System.out.println("4. Soltar pieza en el suelo");
        System.out.print("Elige una opción: ");
    }
}
