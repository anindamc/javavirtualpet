package pets;

import interfaces.MoodDisplay;

public class Dog extends Pet implements MoodDisplay {

    public Dog(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(name + ": WOOF WOOF! <3");
    }

    @Override
    public String mood() {
        if (happiness > 70) return "*" + name + " wags tail* :D";
        if (happiness > 40) return name + " looks calm";
        return name + " looks sad...";
    }
}
