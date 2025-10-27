public class Main {
    public static void main(String[] args) {
        Character[] characters = new Character[6];

        Character havre = new Character("Havre", 26);
        Character obi = new Jedi("Obi Juan Chernobyl", 67);
        Character darthMail = new Sith("Darth Mail", 21);
        Character r2d2 = new Droid("R2D2", 10);
        Character rex = new CloneTrooper("Captain Rex", 32);
        Character boba = new BountyHunter("Boba Fett", 41);


        characters[0] = havre;
        characters[1] = obi;
        characters[2] = darthMail;
        characters[3] = r2d2;
        characters[4] = rex;
        characters[5] = boba;


        Tools.clearConsole();
        for (Character c : characters) {
            System.out.println();
            c.goLive();
            c.action();
            if (c instanceof Jedi) {
                ((Jedi) c).meditate();
            }
            if (c instanceof ForceUser) {
                ((ForceUser) c).useForce();
            }
            if (c instanceof BountyHunter) {
                ((BountyHunter) c).hunt();
            }

        }
    }

}