package lab2;

public class PetManagementTest {
    public static void main(String[] args) {
        Person john = new Employee("John", 30, "Engineer");
        Person alice = new PhDStudent("Alice", 26, "Computer Science", "AI");
        Person tom = new Student("Tom", 21, "Math");

        Animal murka = new Cat("Murka", 5);
        Animal rex = new Dog("Rex", 3);
        Animal rio = new Bird("Rio", 2);

        john.assignPet(murka);
        alice.assignPet(rio); // should not work
        alice.assignPet(rio);

        PersonRegistry registry = new PersonRegistry();
        registry.addPerson(john);
        registry.addPerson(alice);
        registry.addPerson(tom);

        System.out.println("Initial state:");
        System.out.println(registry);

        john.leavePetWith(tom);

        System.out.println("After John leaves pet with Tom:");
        System.out.println(registry);

        john.retrievePetFrom(tom);

        System.out.println("After John retrieves pet from Tom:");
        System.out.println(registry);
    }
}