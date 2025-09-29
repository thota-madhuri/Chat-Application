import java.io.*;
import java.util.*;

public class Main {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\nChat App Menu:");
            System.out.println("1: Signup");
            System.out.println("2: Login");
            System.out.println("3: Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    signup();
                    break;
                case 2:
                    login();
                    break;
                case 3:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // Ensure file exists before using it
    private static File getFile(String filename) throws IOException {
        File file = new File(filename);
        if (!file.exists()) {
            file.createNewFile();
        }
        return file;
    }

    private static void signup() {
        try {
            File file = getFile("users.txt");
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;
            System.out.print("Enter username: ");
            String username = sc.nextLine();
            System.out.print("Enter password: ");
            String password = sc.nextLine();

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts[0].equals(username)) {
                    System.out.println("Username already exists!");
                    reader.close();
                    return;
                }
            }
            reader.close();

            BufferedWriter writer = new BufferedWriter(new FileWriter(file, true));
            writer.write(username + "," + password);
            writer.newLine();
            writer.close();
            System.out.println("Signup successful!");
        } catch (Exception e) {
            System.out.println("Error in signup: " + e.getMessage());
        }
    }

    private static void login() {
        try {
            File file = getFile("users.txt");
            BufferedReader reader = new BufferedReader(new FileReader(file));
            System.out.print("Enter username: ");
            String username = sc.nextLine();
            System.out.print("Enter password: ");
            String password = sc.nextLine();

            String line;
            boolean success = false;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts[0].equals(username) && parts[1].equals(password)) {
                    success = true;
                    break;
                }
            }
            reader.close();

            if (success) {
                System.out.println("Login successful!");
                chat(username);
            } else {
                System.out.println("Invalid credentials!");
            }
        } catch (Exception e) {
            System.out.println("Error in login: " + e.getMessage());
        }
    }

    private static void chat(String username) {
        try {
            File file = getFile("messages.txt");
            BufferedWriter writer = new BufferedWriter(new FileWriter(file, true));
            while (true) {
                System.out.print("Enter message (or type 'exit'): ");
                String msg = sc.nextLine();
                if (msg.equalsIgnoreCase("exit")) break;
                writer.write(username + ": " + msg);
                writer.newLine();
                writer.flush();
            }
            writer.close();
        } catch (Exception e) {
            System.out.println("Error in chat: " + e.getMessage());
        }
    }
}