package classwork.console_game;

public class Human extends Adventurer {
    int ammo, ammoMax;

    public Human(String name, int hp) {
        super(name, hp);
        ammoMax = 20;
        ammo = ammoMax / 2;
    }

    public Human(String name) {
        this(name, 100);
    }

    public Human() {
        this("Dude");
    }

    @Override
    public String getSpecies() {
        return "Human";
    }

    @Override
    public String getSpecialName() {
        return "Ammo";
    }

    @Override
    public int getSpecial() {
        return ammo;
    }

    @Override
    public void setSpecial(int n) {
        ammo = n;
    }

    @Override
    public int getSpecialMax() {
        return ammoMax;
    }

    @Override
    public String attack(Adventurer other) {
        int damage = (int) (Math.random() * 10);
        other.applyDamage(damage);

        return getName() + " attacked " + other.getName() + ", dealing " + damage + "HP damage!\n";
    }

    @Override
    public String support(Adventurer other) {
        other.restoreSpecial(2);
        setSpecial(getSpecial() - 2);
        return "Restored " + 2 + " " + other.getSpecialName() + " to " + other.getName() + "\n";
    }

    @Override
    public String support() {
        restoreSpecial(2);
        setHP(getHP() + 5);
        return getName() + " found 2 ammo on the floor and ate a piece of food\n";
    }

    @Override
    public String specialAttack(Adventurer other) {
        if (getSpecial() >= 10) {
            setSpecial(getSpecial() - 10);
            int damage = (int) (Math.random() * 10 + 10);
            other.applyDamage(damage);

            return getName() + " unleashed a barrage of bullets at " + other.getName() + ", dealing " + damage + "HP damage!\n"; 
        } else {
            return "Not enough ammo\n";
        }
    }
}
