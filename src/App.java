public class App {
    public static void main(String[] args) throws Exception {
       Rover rover = new Rover(0, 0);
        Mapa mapa = new Mapa(rover, 8);
        rover.girarDerecha();
        rover.girarDerecha();

        mapa.avanzarRover();
        System.out.println(mapa);
    }
}
