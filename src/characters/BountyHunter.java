public class BountyHunter extends Character {

    public BountyHunter(String name, int age) {
        super(name, age);
    }

    @Override
    public void action() {
        System.out.println("The bounty hunter " + name + " scans the stars for their next target...");
    }

    public void hunt() {
        System.out.println(name + " begins the hunt — tracking footprints, scanning heat signatures, and loading the blaster. 💰🔫");
    }
}