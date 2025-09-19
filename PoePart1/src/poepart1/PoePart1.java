
package poepart1;

import java.util.Scanner;
public class PoePart1 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Ask user for details
        System.out.print("Enter username: ");
        String username = input.nextLine();

        System.out.print("Enter password: ");
        String password = input.nextLine();

        System.out.print("Enter cellphone number (start with 27): ");
        String cellphone = input.nextLine();

        // Create Login object (registerUser = username, loginUser = password for now)
        Login login = new Login(username, password, cellphone, username, password);

        // Validate username
        if (!login.chechUserName()) {
            System.out.println("Invalid username format. Must contain '_' and be 5 characters or less.");
        }

        // Validate password
        if (!login.checkPassword(password)) {
            System.out.println("Password does not meet complexity requirements.");
        }

        // Validate cellphone number
        if (!login.checkCellphoneNumber()) {
            System.out.println("Invalid cellphone number. Must start with '27' and be 12 digits long.");
        }

        // Try to register
        System.out.println("Registration result: " + login.registerUser());

        // Try to log in
        if (login.loginUser()) {
            System.out.println(login.returnLoginStatus());
        } else {
            System.out.println("Login failed. Please try again.");
        }

        input.close();
    }
}
  
    