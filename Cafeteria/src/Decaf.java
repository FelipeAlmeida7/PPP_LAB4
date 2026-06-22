public class Decaf implements Bebida {

    @Override
    public double calculaCusto() {
        return 6.0;
    }

    @Override
    public String getDescricao() {
        return "Café descafeinado";
    }
}