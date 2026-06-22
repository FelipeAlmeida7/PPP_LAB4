public class HomeTeaterFacade {

    private Amplificador amplificador;
    private Luzes luzes;
    private MaquinaPipoca pipoca;
    private Projetor projetor;
    private PlayerStreaming player;
    private Telao tela;


    public HomeTeaterFacade() {

        amplificador = new Amplificador();
        luzes = new Luzes();
        pipoca = new MaquinaPipoca();
        projetor = new Projetor();
        player = new PlayerStreaming();
        tela = new Telao();

    }


    public void assistirFilme(String filme) {

        System.out.println("\n=== PREPARANDO FILME ===");

        pipoca.ligar();

        pipoca.arrebentarPipoca();

        luzes.desligar();

        tela.abaixar();

        projetor.ligar();

        amplificador.ligar();

        amplificador.ajustarVolume(10);

        player.ligar();

        player.play(filme);


        System.out.println("Filme iniciado!");
    }



    public void fimDoFilme() {

        System.out.println("\n=== FINALIZANDO FILME ===");


        player.desligar();

        amplificador.desligar();

        projetor.desligar();

        tela.subir();

        luzes.ligar();

        pipoca.desligar();


        System.out.println("Sessão encerrada.");
    }
}