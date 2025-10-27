public class Jedi extends Character implements ForceUser {

    public Jedi(String name, int age) {
        super(name, age);
    }

    @Override
    public void action() {
        System.out.println("The jedi, " + name + ", is training their lightsaber skills.");
        super.showInfo();
    }

    public void meditate() {
        System.out.println(name + " enters a deep meditation, seeking balance in the Force.");
    }

    @Override
    public void useForce() {
        System.out.println(name + " channels the Force to maintain peace in the galaxy.");
    }
}
