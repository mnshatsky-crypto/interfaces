public class LightTank extends BaseTank {
    public LightTank(String name) {
        super(name, 20, 80);
    }

    public void takeDamage(int damage) {
        int real = damage - 5;
        System.out.println(name + " (лёгкий): ПРОБИТ! Урон " + real);
    }
}