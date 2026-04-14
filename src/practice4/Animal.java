package practice4;

public class Animal {
	
	protected String name;
	protected int age;
	
	public Animal(String name,int age) {
		this.name = name;
		this.age = age;
	}
	public void breathe() {
		System.out.println("Animal is breathing");
	}
	
	public void move() {
		System.out.println(name + " is moving");
	}
}
