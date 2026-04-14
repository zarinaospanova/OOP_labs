package lab3;

public class Test {
	public static void main(String[] args) {

        Dog1 dog = new Dog1("Rex", 5);
        dog.feed();
        dog.play();

        Person1 p = new Person1("Aruzhan", 19);
        p.setPet(dog);

        Person1 copy = p.clone();

        System.out.println(p);
        System.out.println(copy);

        System.out.println("Compare persons: " + p.compareTo(copy));
        System.out.println("Compare animals: " + dog.compareTo(dog.clone()));
    }
}
