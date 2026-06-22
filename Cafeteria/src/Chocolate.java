public class Chocolate implements Bebida {

    private Bebida bebida;

    public Chocolate(Bebida bebida) {
        this.bebida = bebida;
    }


    @Override
    public double calculaCusto() {
        return bebida.calculaCusto() + 3.0;
    }


    @Override
    public String getDescricao() {
        return bebida.getDescricao() + " com chocolate";
    }
}