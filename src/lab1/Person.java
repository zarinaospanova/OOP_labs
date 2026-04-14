package lab1;

public class Person {
    private final Gender gender;
    private final String name;

    public Person(String name, Gender gender) {
        this.name = name;
        this.gender = gender;
    }

    public Gender getGender() {
        return gender;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name + " (" + gender + ")";
    }
}