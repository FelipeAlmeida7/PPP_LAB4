public class Leite implements Bebida {

    private Bebida bebida;

    public Leite(Bebida bebida) {
        this.bebida = bebida;
    }


    @Override
    public double calculaCusto() {
        return bebida.calculaCusto() + 2.0;
    }


    @Override
    public String getDescricao() {
        return bebida.getDescricao() + " com leite";
    }
}