package classwork.console_game;

public class Human extends Adventurer {
    int stamina;

    public Human(String name, int hp) {
        super(name, hp);
        this.stamina = 10;
    }

    @Override
    public String getSpecialName() {
        return "Stamina";
    }

    @Override
    public int getSpecial() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getSpecial'");
    }

    @Override
    public void setSpecial(int n) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setSpecial'");
    }

    @Override
    public int getSpecialMax() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getSpecialMax'");
    }

    @Override
    public String attack(Adventurer other) {
        other.applyDamage(15);

        return this.getName() + " attacked " + other.getName() + "!";
    }

    @Override
    public String support(Adventurer other) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'support'");
    }

    @Override
    public String support() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'support'");
    }

    @Override
    public String specialAttack(Adventurer other) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'specialAttack'");
    }
}
