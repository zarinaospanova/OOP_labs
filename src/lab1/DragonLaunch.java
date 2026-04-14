package lab1;

public class DragonLaunch {

    private int boys = 0;
    private boolean willEat = false;

    public void kidnap(Person p) {
        if (willEat) return;

        if (p.getGender() == Gender.BOY) {
            boys++;
        } else {
            if (boys > 0) {
                boys--;
            } else {
                willEat = true;
            }
        }
    }

    public boolean willDragonEatOrNot() {
        return willEat || boys > 0;
    }

    public static void main(String[] args) {
        DragonLaunch d = new DragonLaunch();

        String line = "BBGG";

        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);

            if (c == 'B') {
                d.kidnap(new Person("P" + i, Gender.BOY));
            } else if (c == 'G') {
                d.kidnap(new Person("P" + i, Gender.GIRL));
            }
        }

        System.out.println(d.willDragonEatOrNot());
    }
}