public class Character {
    protected final String name;
    protected final int age;

    public Character(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void action() {
        System.out.println("The character, " + name + ", is doing something...");
    }

    public void showInfo() {
        System.out.println(name + " is " + age + " years old.");
    }

    public final void goLive() {
        System.out.println("🎥 " + name + " is now LIVE across the galaxy! Tune in for chaos and cosmic drama!");
    }

}
