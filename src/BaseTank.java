public class BaseTank implements Tank {
    protected String name;
    protected int armor;
    protected int speed;

    public BaseTank(String name, int armor, int speed) {
        this.name = name;
        this.armor = armor;
        this.speed = speed;
    }

    public void move() {
        System.out.println(name + " едет " + speed + " км/ч");
    }

    public void fire() {
        System.out.println(name + " -> БАБАХ!");
    }

    public void takeDamage(int damage) {
        System.out.println(name + " получил " + damage + " урона");
    }
}