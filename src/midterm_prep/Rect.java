package midterm_prep;

public class Rect extends Shape{
	public Rect(String color) {
		super(color);
	}
	
	@Override
	public void draw() {
		super.describe();
		System.out.println("Drawing a rect");
	}
	
	public static void main(String args[]) {
		Shape s1 = new Circle("Red");
		Shape s2 = new Rect("Blue");
		
		s1.draw();
		System.out.println();
		s2.draw();
	}
}
