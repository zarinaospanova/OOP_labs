package lab3;

public abstract class Animal1 implements Comparable<Animal1>, Cloneable, Feedable, Playable {
    private String name;
    private int age;

    public Animal1(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public Animal1(Animal1 other) {
        this.name = other.name;
        this.age = other.age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public abstract String getSound();

    @Override
    public int compareTo(Animal1 o) {
        return Integer.compare(this.age, o.age);
    }

    @Override
    public void feed() {
        System.out.println(name + " is eating");
    }

    @Override
    public void play() {
        System.out.println(name + " is playing");
    }

    @Override
    public abstract Animal1 clone();

    @Override
    public String toString() {
        return "Animal{name='" + name + "', age=" + age + "}";
    }
}