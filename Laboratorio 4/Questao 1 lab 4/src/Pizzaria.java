public class Pizzaria {

    public static void main(String[] args) {

        // Pizza Marguerita:
        // Massa fina + queijo + tomate

        Pizza marguerita = new MassaFinaPizza();
        marguerita = new Queijo(marguerita);
        marguerita = new Tomate(marguerita);

        System.out.println("MARGUERITA");
        System.out.println(marguerita.getDescricao());
        System.out.println("R$ " + marguerita.getCusto());

        System.out.println();

        // Pizza Portuguesa:
        // Massa espessa + queijo + ovo + tomate

        Pizza portuguesa = new MassaEspessaPizza();
        portuguesa = new Queijo(portuguesa);
        portuguesa = new Ovo(portuguesa);
        portuguesa = new Tomate(portuguesa);

        System.out.println("PORTUGUESA");
        System.out.println(portuguesa.getDescricao());
        System.out.println("R$ " + portuguesa.getCusto());
    }
}