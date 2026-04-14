package practice3;

public class Animal {
	String name;
	
	public Animal() {
		name = "Unknown";
	}
	
	public Animal(String name) {
		this.name = name;
	}
	
	public void move() {
		System.out.println("Animal moves ... ");
	}
	
	public void move(int distance) {
		System.out.println("Animal moved "+ distance + "meters");
	}
}
