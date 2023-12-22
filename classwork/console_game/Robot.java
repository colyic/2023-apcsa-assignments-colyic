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
    public String getSpecies() {
        return "Robot";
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
        int damage = (int) (Math.random() * 30);
        other.applyDamage(damage);

        if (damage == 0) {
            return "Oops! " + getName() + " missed\n";
        } else {
            return getName() + " shot a cube at " + other.getName() + ", dealing " + damage + "HP damage!\n";
        }
    }

    @Override
    public String support(Adventurer other) {
        other.restoreSpecial(1);
        setSpecial(getSpecial() - 1);
        return "Restored " + 1 + " " + other.getSpecialName() + " to " + other.getName() + "\n";
    }

    @Override
    public String support() {
        restoreSpecial(1);
        setHP(getHP() + 1);
        return getName() + " found a charging port and cooled off\n";
    }

    @Override
    public String specialAttack(Adventurer other) {
        if (getSpecial() >= 10) {
            setSpecial(getSpecial() - 10);
            int damage = (int) (Math.random() * 10 + 20);
            other.applyDamage(damage);

            return getName() + " shot lasers at " + other.getName() + ", dealing " + damage + "HP damage!\n"; 
        } else {
            return "Not enough battery\n";
        }
    }
}
