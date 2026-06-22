public class Pizzaria {

    public static void main(String[] args) {


        Pizza marguerita = new MassaFinaPizza();

        marguerita = new Queijo(marguerita);
        marguerita = new Tomate(marguerita);


        System.out.println(marguerita.getDescricao());
        System.out.println(marguerita.getCusto());


        Pizza portuguesa = new MassaEspessaPizza();

        portuguesa = new Queijo(portuguesa);
        portuguesa = new Ovo(portuguesa);
        portuguesa = new Tomate(portuguesa);


        System.out.println(portuguesa.getDescricao());
        System.out.println(portuguesa.getCusto());
    }
}