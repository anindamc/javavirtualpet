package pets;

import interfaces.MoodDisplay;

public class Cat extends Pet implements MoodDisplay {

    public Cat(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(name + ": Meow~");
    }

    @Override
    public String mood() {
        if (happiness > 70) return name + " is purring!";
        if (happiness > 40) return name + " seems fine.";
        return name + " looks annoyed...";
    }
}