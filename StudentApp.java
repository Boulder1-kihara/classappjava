import java.util.Scanner;

public class StudentApp {
    public static void main(String[] args) {
        // Initialize Scanner for user input
        Scanner input = new Scanner(System.in);

        // Prompting user for input
        System.out.print("Enter Student ID: ");
        String id = input.nextLine();

        System.out.print("Enter Name: ");
        String name = input.nextLine();

        System.out.print("Enter Course: ");
        String course = input.nextLine();

        // Instantiate StudentRecord object with provided data
        StudentRecord student = new StudentRecord(id, name, course);

        // Call displayInfo method
        student.displayInfo();

        // Close the scanner
        input.close();
    }
}