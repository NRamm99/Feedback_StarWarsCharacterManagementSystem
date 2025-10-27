public class Droid extends Character {

    public Droid(String name, int age) {
        super(name, age);
    }

    @Override
    public void action() {
        System.out.println("The droid, " + name + ", is calculating the odds of survival... and they don't look good.");
        super.showInfo();
    }
}
