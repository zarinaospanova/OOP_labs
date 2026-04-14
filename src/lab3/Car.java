package lab3;

public class Car implements Movable {
	private String model;
    private int x;
    private int y;

    public Car(String model) {
        this.model = model;
    }

    @Override
    public void move(int x, int y) {
        this.x = x;
        this.y = y;
        System.out.println("Car " + model + " moved to (" + x + ", " + y + ")");
    }
}
