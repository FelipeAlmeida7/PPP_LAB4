public class Cafeteria {

    public static void main(String[] args) {


        // Espresso com leite e chocolate

        Bebida espresso = new Expresso();

        espresso = new Leite(espresso);
        espresso = new Chocolate(espresso);


        System.out.println("Bebida:");
        System.out.println(espresso.getDescricao());

        System.out.println("Preço: R$ "
                + espresso.calculaCusto());



        System.out.println();



        // Decaf com canela e leite

        Bebida decaf = new Decaf();

        decaf = new Canela(decaf);
        decaf = new Leite(decaf);


        System.out.println("Bebida:");
        System.out.println(decaf.getDescricao());

        System.out.println("Preço: R$ "
                + decaf.calculaCusto());
    }
}