public class Cafeteria {

    public static void main(String[] args) {

        Bebida cafe1 = new Espresso();
        cafe1 = new Leite(cafe1);
        cafe1 = new Canela(cafe1);

        System.out.println(cafe1.getDescricao());
        System.out.println("R$ " + cafe1.calculaCusto());

        System.out.println();

        Bebida cafe2 = new Decaf();
        cafe2 = new Chocolate(cafe2);
        cafe2 = new Leite(cafe2);

        System.out.println(cafe2.getDescricao());
        System.out.println("R$ " + cafe2.calculaCusto());
    }
}