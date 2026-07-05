public class Main {
    public static void main(String[] args) {
        Cappuccino capp = new Cappuccino();
        Cafe cafe = new Cafe();
        Cha cha = new Cha();

        System.out.println(capp.receita());
        System.out.println(cafe.receita());
        System.out.println(cha.receita());
    }
}
