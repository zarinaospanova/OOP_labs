package practice3;

public class Main1 {
	public static void main(String[] args) {
		Dog d1 = new Dog();
		d1.move();
		
		Dog d2 = new Dog("Sharik");
		d2.move();
		d2.move(10);
	}
}
