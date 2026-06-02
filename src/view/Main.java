package view;

import java.util.ArrayList;
import java.util.Scanner;
import model.Student;
import controller.StudentManager;

public class Main {

    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        Scanner scanner = new Scanner(System.in);

        // Pre-load test data
        manager.loadTestData();

        int choice = -1;
        do {
            System.out.println("\n*** STUDENT MANAGEMENT SYSTEM ***");
            System.out.println("1. Add student");
            System.out.println("2. List all students");
            System.out.println("3. Sort by score descending");
            System.out.println("4. Sort by ID ascending");
            System.out.println("5. Filter students by minimum score");
            System.out.println("6. Search student by ID (Bonus)");
            System.out.println("0. Exit");
            System.out.print("Choice: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice! Please enter an integer number.");
                continue;
            }

            switch (choice) {
                case 1:
                    manager.addStudent();
                    break;

                case 2:
                    System.out.println("\n--- Current Student List ---");
                    manager.printAll();
                    break;

                case 3:
                    manager.sortByScoreDescending();
                    System.out.println("\n--- Sorted by Score Descending (Tie -> Name Ascending) ---");
                    manager.printAll();
                    break;

                case 4:
                    manager.sortByIdAscending();
                    System.out.println("\n--- Sorted by ID Ascending ---");
                    manager.printAll();
                    break;

                case 5:
                    System.out.print("Enter minimum score threshold: ");
                    try {
                        double minScore = Double.parseDouble(scanner.nextLine());
                        ArrayList<Student> filteredList = manager.filterByMinScore(minScore);

                        System.out.println("\n--- Filtered Results (Score >= " + minScore + ") ---");
                        if (filteredList.isEmpty()) {
                            System.out.println("No students match the criteria.");
                        } else {
                            for (int i = 0; i < filteredList.size(); i++) {
                                System.out.println(filteredList.get(i));
                            }
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Error: Invalid input score!");
                    }
                    break;
                case 6:
                    System.out.print("Enter student ID to search: ");
                    String searchId = scanner.nextLine().trim();
                    Student foundStudent = manager.binarySearchById(searchId);

                    if (foundStudent != null) {
                        System.out.println("Student Found: " + foundStudent);
                    } else {
                        System.out.println("Student with ID '" + searchId + "' not found.");
                    }
                    break;
                case 0:
                    System.out.println("Exiting program. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option! Please try again.");
            }
        } while (choice != 0);

        scanner.close();
    }
}
