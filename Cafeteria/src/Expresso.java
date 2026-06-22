public class Expresso implements Bebida {

    @Override
    public double calculaCusto() {
        return 5.0;
    }

    @Override
    public String getDescricao() {
        return "Café Espresso";
    }
}