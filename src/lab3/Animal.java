package lab3;

public abstract class Animal {
	protected String name;
	protected int age;
	
	public Animal(String name,int age) {
		this.name = name;
		this.age = age;
	}
	
	public void sleep() {
		System.out.println(name + " is sleeping");
	}
	
	public abstract void makeSound();
}
