package lab3;

public class Plane implements FlyableMovable{
	private String model;
    private int x;
    private int y;

    public Plane(String model) {
        this.model = model;
    }

    @Override
    public void move(int x, int y) {
        this.x = x;
        this.y = y;
        System.out.println("Plane " + model + " moved to (" + x + ", " + y + ")");
    }

    @Override
    public void fly() {
        System.out.println("Plane " + model + " is flying");
    }
}
