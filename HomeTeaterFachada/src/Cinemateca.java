public class Cinemateca {

    public static void main(String[] args) {


        HomeTeaterFacade cinema = new HomeTeaterFacade();


        cinema.assistirFilme("Interestelar");


        System.out.println("\nAssistindo filme...\n");


        cinema.fimDoFilme();

    }
}