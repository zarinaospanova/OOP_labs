package lab3;

public class Cat1 extends Animal1{
	private String color;

    public Cat1(String name, int age, String color) {
        super(name, age);
        this.color = color;
    }

    public Cat1(Cat1 other) {
        super(other);
        this.color = other.color;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public String getSound() {
        return "Meow";
    }

    @Override
    public void feed() {
        System.out.println(getName() + " is eating fish.");
    }

    @Override
    public Cat1 clone() {
        return new Cat1(this);
    }

    @Override
    public String toString() {
        return super.toString() + ", color='" + color + "'";
    }
}
