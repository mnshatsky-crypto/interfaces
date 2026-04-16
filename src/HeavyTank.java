public class HeavyTank extends BaseTank {
    public HeavyTank(String name) {
        super(name, 150, 20);
    }

    public void takeDamage(int damage) {
        int real = damage - 50;
        if (real <= 0) {
            System.out.println(name + " (тяжёлый): НЕ ПРОБИТ!");
        } else {
            System.out.println(name + " (тяжёлый): Урон " + real);
        }
    }
}