package lab3;

public class Dog1 extends Animal1 {

    public Dog1(String name, int age) {
        super(name, age);
    }

    public Dog1(Dog1 other) {
        super(other);
    }

    @Override
    public String getSound() {
        return "Woof";
    }

    @Override
    public Dog1 clone() {
        return new Dog1(this);
    }

    @Override
    public String toString() {
        return "Dog{name='" + getName() + "', age=" + getAge() + "}";
    }
}