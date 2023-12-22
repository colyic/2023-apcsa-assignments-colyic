package classwork.console_game;

public class Pigeon extends Adventurer {
    int breadcrumbs, breadcrumbsMax;

    public Pigeon(String name, int hp) {
        super(name, hp);
        breadcrumbsMax = 30;
        breadcrumbs = breadcrumbsMax / 2;
    }

    public Pigeon(String name) {
        this(name, 50);
    }

    public Pigeon() {
        this("Bobby");
    }

    @Override
    public String getSpecies() {
        return "Pigeon";
    }

    @Override
    public String getSpecialName() {
        return "Breadcrumbs";
    }

    @Override
    public int getSpecial() {
        return breadcrumbs;
    }

    @Override
    public void setSpecial(int n) {
        breadcrumbs = n;
    }

    @Override
    public int getSpecialMax() {
        return breadcrumbsMax;
    }

    @Override
    public String attack(Adventurer other) {
        int damage = (int) (Math.random() * 10 + 5);
        other.applyDamage(damage);

        return getName() + " pecked at " + other.getName() + ", dealing " + damage + "HP damage!\n";
    }

    @Override
    public String support(Adventurer other) {
        other.restoreSpecial(5);
        setSpecial(getSpecial() - 5);
        return "Restored " + 5 + " " + other.getSpecialName() + " to " + other.getName() + "\n";
    }

    @Override
    public String support() {
        restoreSpecial(5);
        setHP(getHP() + 5);
        return getName() + " found 5 breadcrumbs on the floor and took a powernap\n";
    }

    @Override
    public String specialAttack(Adventurer other) {
        if (getSpecial() >= 10) {
            setSpecial(getSpecial() - 10);
            int damage = (int) (Math.random() * 10 + 15);
            other.applyDamage(damage);

            return getName() + " summoned their pigeon flock to attack " + other.getName() + ", dealing " + damage + "HP damage!\n"; 
        } else {
            return "Not enough breadcrumbs\n";
        }
    }
}
