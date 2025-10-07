package com.bronze;

import java.util.Scanner;

public class MadLibs1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String adjective1;
        String noun1;
        String name;
        String adjective2;
        String verb1;
        String adjective3;

        System.out.print("Pick an adjective ");
        adjective1 = scanner.nextLine();

        System.out.print("Pick a noun ");
        noun1 = scanner.nextLine();

        System.out.print("Pick a name ");
        name = scanner.nextLine();

        System.out.print("Pick an adjective ");
        adjective2 = scanner.nextLine();

        System.out.print("Pick a verb ");
        verb1 = scanner.nextLine();

        System.out.print("Pick an feeling adjective ");
        adjective3 = scanner.nextLine();

        System.out.println();
        System.out.printf("""
                In a %s village, there lived a %s named %s. %s was very %s. 
                One day %s got caught %s by one of the villagers. The villager was %s to see %s %s.
                """, adjective1, noun1, name, name, adjective2, name, verb1, adjective3, name, verb1);

        scanner.close();
    }
}
