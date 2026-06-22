public class Decaf implements Bebida {

    @Override
    public double calculaCusto() {
        return 7.0;
    }

    @Override
    public String getDescricao() {
        return "Café Descafeinado";
    }
}