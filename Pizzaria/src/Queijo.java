public class Queijo implements Pizza {

    private Pizza pizza;

    public Queijo(Pizza pizza) {
        this.pizza = pizza;
    }

    @Override
    public String getDescricao() {
        return pizza.getDescricao() + ", queijo";
    }

    @Override
    public double getCusto() {
        return pizza.getCusto() + 5;
    }
}