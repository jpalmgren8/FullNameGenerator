package com.pluralsight;

import java.util.Scanner;

public class FullNameApplication {
    public static void main(String[] args) {

        // Declaration of keyboard scanner for user input
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Please enter your first name:");
        String firstName = keyboard.nextLine();

        System.out.print("Optional - Please enter your middle name or initial:");
        String middleName = keyboard.nextLine();

        System.out.print("Please enter your last name:");
        String lastName = keyboard.nextLine();

        System.out.print("Optional - Please enter your suffix (Ex: PHD, Jr, etc):");
        String suffixName = keyboard.nextLine();

        firstName = firstName.trim();
        middleName = middleName.trim();
        lastName = lastName.trim();
        suffixName = suffixName.trim();

        if (middleName.isEmpty() && suffixName.isEmpty()) {

            String firstlastName = firstName + " " + lastName;
            System.out.println(firstlastName);
        } else if (middleName.isEmpty()) {

            String firstlastsuffixName = firstName + " " + lastName + ", " + suffixName;
            System.out.println(firstlastsuffixName);
        } else if (suffixName.isEmpty()) {

            String firstmiddlelastName = firstName + " " + middleName + " " + lastName;
            System.out.println(firstmiddlelastName);
        } else {

            String fullName = firstName + " " + middleName + " " + lastName + ", " + suffixName;
            System.out.println(fullName);
        }


    }
}
