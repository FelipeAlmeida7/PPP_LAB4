public class Tomate implements Pizza {

    private Pizza pizza;

    public Tomate(Pizza pizza) {
        this.pizza = pizza;
    }

    @Override
    public String getDescricao() {
        return pizza.getDescricao() + ", tomate";
    }

    @Override
    public double getCusto() {
        return pizza.getCusto() + 3;
    }
}