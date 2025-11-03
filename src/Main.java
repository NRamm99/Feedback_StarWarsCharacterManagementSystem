import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Character> characters = new ArrayList<>();

        Character havre = new Character("Havre", 26);
        Character obi = new Jedi("Obi Juan Chernobyl", 67);
        Character darthMail = new Sith("Darth Mail", 21);
        Character r2d2 = new Droid("R2D2", 10);
        Character rex = new CloneTrooper("Captain Rex", 32);
        Character boba = new BountyHunter("Boba Fett", 41);

        characters.add(havre);
        characters.add(obi);
        characters.add(darthMail);
        characters.add(r2d2);
        characters.add(rex);
        characters.add(boba);

        Tools.clearConsole();
        for (Character c : characters) {
            System.out.println();
            c.goLive();
            c.action();
            if (c instanceof Jedi jedi) {
                jedi.meditate();
            }
            if (c instanceof ForceUser forceUser) {
                forceUser.useForce();
            }
            if (c instanceof BountyHunter bountyHunter) {
                bountyHunter.hunt();
            }

        }
    }

}