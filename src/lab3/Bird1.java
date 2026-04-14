package lab3;

public class Bird1 implements FlyableMovable{
	 private String name;
	    private int x;
	    private int y;

	    public Bird1(String name) {
	        this.name = name;
	    }

	    @Override
	    public void move(int x, int y) {
	        this.x = x;
	        this.y = y;
	        System.out.println("Bird " + name + " moved to (" + x + ", " + y + ")");
	    }

	    @Override
	    public void fly() {
	        System.out.println("Bird " + name + " is flying");
	    }
}
