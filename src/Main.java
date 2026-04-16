public class Main {
    public static void main(String[] args) {
        Tank t1 = new LightTank("Лёгкий");
        Tank t2 = new HeavyTank("Тяжёлый");

        t1.move();
        t2.move();

        System.out.println("ВЫСТРЕЛ 30");
        t1.takeDamage(30);
        t2.takeDamage(30);
    }
}