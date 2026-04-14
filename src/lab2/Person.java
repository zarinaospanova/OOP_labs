package lab2;

import java.util.Objects;

public abstract class Person {
    private String name;
    private int age;
    private Animal pet;
    private Animal originalPet;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
        this.pet = null;
        this.originalPet = null;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public Animal getPet() {
        return pet;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public boolean canAcceptPet(Animal pet) {
        return true;
    }

    public void assignPet(Animal pet) {
        if (pet == null) {
            System.out.println(name + " cannot get a null pet.");
            return;
        }

        if (!canAcceptPet(pet)) {
            System.out.println(name + " cannot take pet: " + pet.getClass().getSimpleName());
            return;
        }

        this.pet = pet;
    }

    public void removePet() {
        this.pet = null;
    }

    public boolean hasPet() {
        return pet != null;
    }

    public void leavePetWith(Person caretaker) {
        if (caretaker == null) {
            System.out.println("Caretaker is null.");
            return;
        }

        if (!this.hasPet()) {
            System.out.println(this.name + " does not have a pet to leave.");
            return;
        }

        if (caretaker.hasPet()) {
            System.out.println(caretaker.getName() + " already has a pet.");
            return;
        }

        if (!caretaker.canAcceptPet(this.pet)) {
            System.out.println(caretaker.getName() + " cannot accept this pet.");
            return;
        }

        caretaker.pet = this.pet;
        this.originalPet = this.pet;
        this.pet = null;

        System.out.println(this.name + " left pet with " + caretaker.getName());
    }

    public void retrievePetFrom(Person caretaker) {
        if (caretaker == null) {
            System.out.println("Caretaker is null.");
            return;
        }

        if (this.pet != null) {
            System.out.println(this.name + " already has a pet.");
            return;
        }

        if (caretaker.pet == null) {
            System.out.println(caretaker.getName() + " has no pet to return.");
            return;
        }

        this.pet = caretaker.pet;
        caretaker.pet = null;
        this.originalPet = null;

        System.out.println(this.name + " retrieved pet from " + caretaker.getName());
    }

    public abstract String getOccupation();

    @Override
    public String toString() {
        return getClass().getSimpleName() +
                "{name='" + name + '\'' +
                ", age=" + age +
                ", occupation='" + getOccupation() + '\'' +
                ", pet=" + (pet == null ? "none" : pet.toString()) +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Person)) return false;
        Person person = (Person) o;
        return age == person.age && Objects.equals(name, person.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }
}