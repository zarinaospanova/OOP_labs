package lab3;

public class Person1 implements Comparable<Person1>, Cloneable {
    private String name;
    private int age;
    private Animal1 pet;

    public Person1(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public Person1(Person1 other) {
        this.name = other.name;
        this.age = other.age;
        this.pet = (other.pet == null ? null : other.pet.clone());
    }

    public String getName() {
        return name;
    }

    public void setPet(Animal1 pet) {
        this.pet = pet;
    }

    public Animal1 getPet() {
        return pet;
    }

    @Override
    public int compareTo(Person1 o) {
        return this.name.compareToIgnoreCase(o.name);
    }

    @Override
    public Person1 clone() {
        return new Person1(this);
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age +
                ", pet=" + (pet == null ? "none" : pet.toString()) + "}";
    }
}