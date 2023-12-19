package classwork.console_game;

public class Robot extends Adventurer {
    int battery, batteryMax;

    public Robot(String name, int hp) {
        super(name, hp);
        batteryMax = 10;
        battery = batteryMax / 2;
    }

    public Robot(String name) {
        this(name, 125);
    }

    public Robot() {
        this("Jim");
    }

    @Override
    public String getSpecialName() {
        return "Battery";
    }

    @Override
    public int getSpecial() {
        return battery;
    }

    @Override
    public void setSpecial(int n) {
        battery = n;
    }

    @Override
    public int getSpecialMax() {
        return batteryMax;
    }

    @Override
    public String attack(Adventurer other) {
        int damage = (int) Math.random() * 30;
        other.applyDamage(damage);

        return getName() + " pecked at " + other.getName() + ", " + "dealing" + damage + "HP damage!";
    }

    @Override
    public String support(Adventurer other) {
        other.restoreSpecial(5);
        setSpecial(getSpecial() - 5);
        return "Restored " + 5 + " " + other.getSpecialName() + " to " + other.getName();
    }

    @Override
    public String support() {
        restoreSpecial(5);
        setHP(getHP() + 1);
        return getName() + " found 5 breadcrumbs on the floor and took a powernap";
    }

    @Override
    public String specialAttack(Adventurer other) {
        if (getSpecial() >= 10) {
            setSpecial(getSpecial() - 10);
            int damage = (int) Math.random() * 10 + 15;
            other.applyDamage(damage);

            return getName() + " summoned their pigeon flock to attack " + other.getName() + ", " + "dealing" + damage + "HP damage!"; 
        } else {
            return "Not enough breadcrumbs";
        }
    }
}
