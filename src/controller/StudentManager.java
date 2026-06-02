package controller;

import java.util.ArrayList;
import java.util.Scanner;
import model.Student;

public class StudentManager {

    private ArrayList<Student> students;
    Scanner scanner = new Scanner(System.in);

    // Constructor
    public StudentManager() {
        this.students = new ArrayList<>();
    }

    // Method to pre-load 8 sample students
    public void loadTestData() {
        this.students.add(new Student("ST003", "Linh", 9.2));
        this.students.add(new Student("ST001", "An", 8.5));
        this.students.add(new Student("ST002", "Bao", 8.5));
        this.students.add(new Student("ST005", "Chinh", 6.4));
        this.students.add(new Student("ST004", "Dat", 7.8));
        this.students.add(new Student("ST008", "Hoang", 9.5));
        this.students.add(new Student("ST007", "Giang", 5.0));
        this.students.add(new Student("ST006", "Hai", 7.8));

        System.out.println("System: 8 sample student records loaded successfully.");
        System.out.println("------------------------------------------------");
    }

    private boolean isIdDuplicate(String id) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId().equalsIgnoreCase(id)) {
                return true;
            }
        }
        return false;
    }

    public void addStudent() {
        System.out.println("\n--- Add New Student ---");

        // 1. Input and Validate ID (Immediate validation for empty and duplicate)
        String id = "";
        while (true) {
            System.out.print("Enter ID (e.g., ST009): ");
            id = scanner.nextLine().trim();
            if (id.isEmpty()) {
                System.out.println("Error: ID cannot be empty! Please try again.");
            } else if (isIdDuplicate(id)) {
                System.out.println("Error: Student ID '" + id + "' already exists! Please enter a unique ID.");
            } else {
                break;
            }
        }

        // 2. Input and Validate Name
        String name = "";
        while (true) {
            System.out.print("Enter Name: ");
            name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("Error: Name cannot be empty! Please try again.");
            } else {
                break; // Valid Name, break the loop
            }
        }

        // 3. Input and Validate Score (Immediate validation for format and range)
        double score = -1;
        while (true) {
            System.out.print("Enter Score (0.0 - 10.0): ");
            try {
                score = Double.parseDouble(scanner.nextLine());
                if (score < 0 || score > 10) {
                    System.out.println("Error: Score must be between 0.0 and 10.0! Please try again.");
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid score format! Please enter a valid number.");
            }
        }

        Student newStudent = new Student(id, name, score);
        students.add(newStudent);
        System.out.println("Success: Student added successfully!");
    }

    // Print all students
    public void printAll() {
        if (students.isEmpty()) {
            System.out.println("The list is empty.");
            return;
        }
        for (int i = 0; i < students.size(); i++) {
            System.out.println(students.get(i));
        }
    }

    // Sort by score descending (If tie -> name ascending)
    public void sortByScoreDescending() {
        int n = students.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                Student s1 = students.get(j);
                Student s2 = students.get(j + 1);

                boolean needSwap = false;
                if (s1.getScore() < s2.getScore()) {
                    needSwap = true;
                } else if (s1.getScore() == s2.getScore()) {
                    if (s1.getName().compareToIgnoreCase(s2.getName()) > 0) {
                        needSwap = true;
                    }
                }

                if (needSwap) {
                    students.set(j, s2);
                    students.set(j + 1, s1);
                }
            }
        }
    }

    // Sort by ID ascending
    public void sortByIdAscending() {
        int n = students.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                Student s1 = students.get(j);
                Student s2 = students.get(j + 1);

                if (s1.getId().compareToIgnoreCase(s2.getId()) > 0) {
                    students.set(j, s2);
                    students.set(j + 1, s1);
                }
            }
        }
    }

    // Filter students with score >= minScore
    public ArrayList<Student> filterByMinScore(double minScore) {
        ArrayList<Student> result = new ArrayList<>();
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getScore() >= minScore) {
                result.add(students.get(i));
            }
        }
        return result;
    }
// BONUS: Binary Search by ID

    public Student binarySearchById(String id) {
        sortByIdAscending();
        int left = 0;
        int right = students.size() - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            Student midStudent = students.get(mid);
            int compareResult = midStudent.getId().compareToIgnoreCase(id);

            if (compareResult == 0) {
                return midStudent;
            } else if (compareResult < 0) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return null;
    }
}
