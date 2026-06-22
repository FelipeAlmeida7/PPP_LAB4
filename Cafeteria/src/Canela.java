public class Canela implements Bebida {

    private Bebida bebida;

    public Canela(Bebida bebida) {
        this.bebida = bebida;
    }


    @Override
    public double calculaCusto() {
        return bebida.calculaCusto() + 1.0;
    }


    @Override
    public String getDescricao() {
        return bebida.getDescricao() + " com canela";
    }
}