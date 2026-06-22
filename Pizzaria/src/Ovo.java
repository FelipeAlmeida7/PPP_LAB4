public class Ovo implements Pizza {

    private Pizza pizza;

    public Ovo(Pizza pizza) {
        this.pizza = pizza;
    }

    @Override
    public String getDescricao() {
        return pizza.getDescricao() + ", ovo";
    }

    @Override
    public double getCusto() {
        return pizza.getCusto() + 4;
    }
}