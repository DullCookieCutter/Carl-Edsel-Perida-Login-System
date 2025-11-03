/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package perida;

import java.util.Scanner;

public class Perida {

    public static void main(String[] args) {
        String[][] users = new String[10][2];
        int userCount = 0;

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n==== LOGIN SYSTEM ====");
            System.out.println("[1] Login");
            System.out.println("[2] Register");
            System.out.println("[3] Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    
                    if (userCount == 0) {
                        System.out.println("No registered users found. Please register first.");
                        break; // Return to the main menu
                    }
                    
                    System.out.println("\n--- LOGIN ---");
                    System.out.print("Enter username: ");
                    String loginUsername = scanner.nextLine();
                    System.out.print("Enter password: ");
                    String loginPassword = scanner.nextLine();

                    boolean loginSuccess = false;

                    for (int i = 0; i < userCount; i++) {
                        String savedUsername = users[i][0];
                        String savedPassword = users[i][1];

                        if (loginUsername.equals(savedUsername) && loginPassword.equals(savedPassword)) {
                            System.out.println("Hello, " + loginUsername + "!");
                            loginSuccess = true;
                            break;
                        }
                    }

                    if (!loginSuccess) {
                        System.out.println("Invalid username or password!");
                    }
                    break;

                case "2":
                    System.out.println("\n--- REGISTER ---");

                    if (userCount >= users.length) {
                        System.out.println("Registration failed: Maximum user limit reached. Cannot register new users.");
                        break;
                    }

                    System.out.print("Enter new username: ");
                    String regUsername = scanner.nextLine();
                    System.out.print("Enter new password: ");
                    String regPassword = scanner.nextLine();
                    System.out.print("Confirm password: ");
                    String confirmPassword = scanner.nextLine();

                    boolean usernameExists = false;

                    for (int i = 0; i < userCount; i++) {
                        if (regUsername.equals(users[i][0])) {
                            usernameExists = true;
                            break;
                        }
                    }

                    if (usernameExists) {
                        System.out.println("Registration failed: Username already exists!");
                    }
                    else if (!regPassword.equals(confirmPassword)) {
                        System.out.println("Registration failed: Password and confirmation password do not match!");
                    }
                    else {
                        users[userCount][0] = regUsername;
                        users[userCount][1] = regPassword;
                        userCount++;
                        System.out.println("Registration successful! You can now log in.");
                    }
                    break;

                case "3":
                    System.out.println("\nGoodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option. Please choose 1, 2, or 3.");
            }
        }
        scanner.close();
    }
    
}
