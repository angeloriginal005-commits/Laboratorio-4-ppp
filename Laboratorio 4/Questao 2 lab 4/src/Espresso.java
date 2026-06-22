public class Espresso implements Bebida {

    @Override
    public double calculaCusto() {
        return 8.0;
    }

    @Override
    public String getDescricao() {
        return "Café Espresso";
    }
}
