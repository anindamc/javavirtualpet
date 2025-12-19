package pets;

import interfaces.Actions;

public abstract class Pet implements Actions {
    protected String name;
    protected int hunger;      // 0 = full, 100 = starving
    protected int happiness;   // 0 = sad, 100 = happy
    protected int energy;      // 0 = exhausted, 100 = full
    protected int cleanliness; // 0 = dirty, 100 = clean

    public Pet(String name) {
        this.name = name;
        this.hunger = 30;
        this.happiness = 70;
        this.energy = 70;
        this.cleanliness = 70;
    }

    public abstract void makeSound();

    // Shared behaviors
    @Override
    public void feed() {
        hunger -= 25;
        if (hunger < 0) hunger = 0;
        System.out.println(name + " ate some food!");
    }

    @Override
    public void play() {
        happiness += 20;
        energy -= 15;
        hunger += 10;
        if (happiness > 100) happiness = 100;
        System.out.println(name + " played happily!");
    }

    @Override
    public void clean() {
        cleanliness = 100;
        System.out.println(name + " is now clean!");
    }

    @Override
    public void sleep() {
        energy = 100;
        hunger += 15;
        System.out.println(name + " took a nap!");
    }

    // Natural decay each cycle
    public void tickTime() {
        hunger += 5;
        energy -= 5;
        cleanliness -= 3;
        happiness -= 2;

        if (hunger > 100) hunger = 100;
        if (cleanliness < 0) cleanliness = 0;
        if (energy < 0) energy = 0;
        if (happiness < 0) happiness = 0;
    }

    public boolean isAlive() {
        return hunger < 100 && energy > 0;
    }

    public void printStats() {
        System.out.println("---- " + name + "'s Stats ----");
        System.out.println("Hunger: " + hunger + "/100");
        System.out.println("Happiness: " + happiness + "/100");
        System.out.println("Energy: " + energy + "/100");
        System.out.println("Cleanliness: " + cleanliness + "/100");
        System.out.println("---------------------------");
    }

    public String getName() {
        return name;
    }
}
