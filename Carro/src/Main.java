public class Main {

    public static void main(String[] args) {

        CarroFacade carro = new CarroFacade();

        carro.iniciarCorrida();

        System.out.println("\nCarro em movimento...\n");

        carro.finalizarCorrida();
    }
}