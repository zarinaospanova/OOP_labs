package practice4;

public class Main {
	public static void main(String[] args) {
		
		Cat cat = new Cat("Marsik",1,"white");
		Student student = new Student("Zarina",18,"KBTU",3.64);
		
		Restaurant delpapa = new Restaurant("Del Papa");
		
		cat.breathe();
		cat.move();
		cat.eatPizza();
		
		System.out.println();
		
		student.breathe();
		student.move();
		student.eat();
		student.eatPizza();
		student.takeLaptop();
		student.dance();
		
		System.out.println();
		
		delpapa.servePizza(cat);
		System.out.println();
		delpapa.servePizza(student);
	}
}
