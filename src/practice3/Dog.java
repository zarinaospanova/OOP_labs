package practice3;

public class Dog extends Animal{
	public Dog() {
		super();
	}
	
	public Dog(String name) {
		super(name);
	}
	
	@Override
	public void move() {
		System.out.println(name + " runs fast!");
	}
}

