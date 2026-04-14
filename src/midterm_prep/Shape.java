package midterm_prep;

public abstract class Shape {
	String color;
	
	public Shape(String color) {
		this.color = color;
	}
	
	public abstract void draw();
	
	public void describe() {
		System.out.println("This is a shape of color:" + color);
	}
}
