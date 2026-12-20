
package Password_Strength;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("==================================");
        System.out.println("       SECUREPASS ANALYZER");
        System.out.println("  Java Cybersecurity Mini Project");
        System.out.println("==================================");

        while (true) {

            System.out.println("\n1. Analyze Password");
            System.out.println("2. Generate Password");
            System.out.println("3. Exit");

            System.out.print("\nEnter your choice: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {

                case "1":

                    System.out.print(
                        "\nEnter a TEST password: "
                    );

                    String password = scanner.nextLine();

                    if (password.isEmpty()) {
                        System.out.println("Password cannot be empty.");
                        break;
                    }

                    if (password.length() > 256) {
                        System.out.println("Password is too long.");
                        break;
                    }

                    PasswordResult result =
                        PasswordAnalyzer.analyze(password);

                    result.display();

                    break;

                case "2":

                    System.out.print(
                        "\nEnter password length (12-128): "
                    );

                    try {
                        int length = Integer.parseInt(
                            scanner.nextLine().trim()
                        );

                        String generated =
                            PasswordGenerator.generate(length);

                        System.out.println(
                            "\nGenerated Password: " + generated
                        );

                        System.out.println(
                            "Store it securely. Do not share it."
                        );

                    } catch (NumberFormatException e) {
                        System.out.println("Enter a valid number.");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }

                    break;

                case "3":

                    System.out.println(
                        "\nThank you for using SecurePass!"
                    );

                    scanner.close();
                    return;

                default:

                    System.out.println(
                        "Invalid choice. Please try again."
                    );
            }
        }
    }
}
