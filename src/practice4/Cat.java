package practice4;

public class Cat extends Animal implements CanHavePizza,Movable{
	
	private String color;
	
	public Cat(String name,int age,String color) {
		super(name,age);
		this.color = color;
	}
	@Override
	public void eatPizza() {
		System.out.println("Cat is eating pizza");
	}
	
	@Override
	public void move() {
		System.out.println(name + " the cat is running");
	}
	
	@Override
	public String toString() {
		return "Cat{name='" + name + "', age=" + age + ", color='" + color + "'}";
	}
}
