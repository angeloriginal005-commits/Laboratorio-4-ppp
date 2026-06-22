public class Leite extends BebidaDecorator {

    public Leite(Bebida bebida) {
        super(bebida);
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