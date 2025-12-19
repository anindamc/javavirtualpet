package game;

import java.util.Scanner;

import pets.Cat;
import pets.Dog;
import pets.Pet;

public class Game {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Virtual Pet!");
        System.out.print("Choose your pet (1 = Dog, 2 = Cat): ");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.print("Name your pet: ");
        String name = sc.nextLine();

        Pet pet;

        if (choice == 1) {
            pet = new Dog(name);
        } else {
            pet = new Cat(name);
        }

        Menu menu = new Menu();

        System.out.println("\nYour pet " + pet.getName() + " has been born!");
        System.out.println("----------------------------------------------");

        while (pet.isAlive()) {
            pet.printStats();
            int action = menu.mainMenu();

            switch (action) {
                case 1 -> pet.feed();
                case 2 -> pet.play();
                case 3 -> pet.clean();
                case 4 -> pet.sleep();
                case 5 -> pet.makeSound();
                case 6 -> {
                    System.out.println("Thanks for playing!");
                    return;
                }
                default -> System.out.println("Invalid option.");
            }

            pet.tickTime();
        }

        System.out.println("\nYour pet has passed away... Do better next time.");
        System.out.println("Game Over.");
    }
}
