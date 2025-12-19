package game;

import java.util.Scanner;

public class Menu {
    private Scanner scanner = new Scanner(System.in);

    public int mainMenu() {
        System.out.println("\nWhat would you like to do?");
        System.out.println("1. Feed");
        System.out.println("2. Play");
        System.out.println("3. Clean");
        System.out.println("4. Sleep");
        System.out.println("5. Hear sound");
        System.out.println("6. Quit");
        System.out.print("Choice: ");
        return scanner.nextInt();
    }
}
