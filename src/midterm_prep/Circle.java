package midterm_prep;

public class Circle extends Shape{
	public Circle(String color) {
		super(color);
	}
	
	@Override
	public void draw() {
		System.out.println("Drawing a circle");
	}
}
