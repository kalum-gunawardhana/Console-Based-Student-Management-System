import java.util.Scanner;

public class StudentManagementSystem {
    private static class Student {
        private final String studentId;
        private final String name;
        private double grade;

        Student(String studentId, String name, double grade) {
            this.studentId = studentId;
            this.name = name;
            this.grade = grade;
        }

        String getStudentId() {
            return studentId;
        }

        String getName() {
            return name;
        }

        double getGrade() {
            return grade;
        }

        void setGrade(double grade) {
            this.grade = grade;
        }
    }

    private static final int CAPACITY = 100;
    private final Student[] students = new Student[CAPACITY];
    private int studentCount = 0;
    private final Scanner scanner = new Scanner(System.in);

    public StudentManagementSystem() {
        addSampleStudent("AZ001", "Amara Silva", 78.0);
        addSampleStudent("AZ002", "Nimal Perera", 64.5);
        addSampleStudent("AZ003", "Ishara Fernando", 89.0);
    }

    private void addSampleStudent(String id, String name, double grade) {
        students[studentCount++] = new Student(id, name, grade);
    }

    private boolean isValidGrade(double grade) {
        return grade >= 0.0 && grade <= 100.0;
    }

    private int findStudentIndex(String targetId) {
        // Linear search: O(n) worst-case time.
        for (int index = 0; index < studentCount; index++) {
            if (students[index].getStudentId().equalsIgnoreCase(targetId.trim())) {
                return index;
            }
        }
        return -1;
    }

    private void addStudent() {
        if (studentCount >= CAPACITY) {
            System.out.println("The student array is full.");
            return;
        }

        System.out.print("Enter student ID: ");
        String id = scanner.nextLine().trim();
        if (id.isEmpty() || findStudentIndex(id) != -1) {
            System.out.println("ID cannot be blank or duplicated.");
            return;
        }

        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Student name cannot be blank.");
            return;
        }

        double grade = readGrade();
        students[studentCount] = new Student(id, name, grade);
        studentCount++;
        System.out.println("Student added successfully.");
    }

    private double readGrade() {
        while (true) {
            System.out.print("Enter grade (0-100): ");
            String input = scanner.nextLine().trim();
            try {
                double grade = Double.parseDouble(input);
                if (isValidGrade(grade)) {
                    return grade;
                }
                System.out.println("Grade must be between 0 and 100.");
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid numeric grade.");
            }
        }
    }

    private void displayStudents() {
        if (studentCount == 0) {
            System.out.println("No student records are available.");
            return;
        }

        System.out.println("\nSTUDENT RECORDS");
        System.out.printf("%-12s %-28s %8s%n", "ID", "NAME", "GRADE");
        System.out.println("------------------------------------------------");
        for (int index = 0; index < studentCount; index++) {
            Student student = students[index];
            System.out.printf("%-12s %-28s %8.1f%n",
                    student.getStudentId(), student.getName(), student.getGrade());
        }
    }

    private void searchStudent() {
        System.out.print("Enter student ID to search: ");
        String id = scanner.nextLine();
        int index = findStudentIndex(id);
        if (index == -1) {
            System.out.println("Student not found.");
        } else {
            Student student = students[index];
            System.out.printf("Found: %s | %s | %.1f%n",
                    student.getStudentId(), student.getName(), student.getGrade());
        }
    }

    private void calculateAverage() {
        if (studentCount == 0) {
            System.out.println("There are no grades to average.");
            return;
        }
        double total = 0.0;
        for (int index = 0; index < studentCount; index++) {
            total += students[index].getGrade();
        }
        System.out.printf("Average grade: %.2f%n", total / studentCount);
    }

    private void sortByGradeDescending() {
        // Bubble sort: O(n^2) average/worst-case time; suitable for small teaching
        // data.
        for (int pass = 0; pass < studentCount - 1; pass++) {
            boolean swapped = false;
            for (int index = 0; index < studentCount - pass - 1; index++) {
                if (students[index].getGrade() < students[index + 1].getGrade()) {
                    Student temporary = students[index];
                    students[index] = students[index + 1];
                    students[index + 1] = temporary;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
        System.out.println("Students sorted by grade (highest first).");
        displayStudents();
    }

    private void removeStudent() {
        System.out.print("Enter student ID to remove: ");
        String id = scanner.nextLine();
        int index = findStudentIndex(id);
        if (index == -1) {
            System.out.println("Student not found.");
            return;
        }

        for (int current = index; current < studentCount - 1; current++) {
            students[current] = students[current + 1];
        }
        students[studentCount - 1] = null;
        studentCount--;
        System.out.println("Student removed successfully.");
    }

    private void printMenu() {
        System.out.println("\nASTRAZENECA CAMPUS - STUDENT MANAGEMENT");
        System.out.println("1. Add student");
        System.out.println("2. Display all students");
        System.out.println("3. Search for a student");
        System.out.println("4. Calculate average grade");
        System.out.println("5. Sort students by grade");
        System.out.println("6. Remove a student");
        System.out.println("0. Exit");
        System.out.print("Select an option: ");
    }

    private void handleMenuEvent(String choice) {
        switch (choice) {
            case "1":
                addStudent();
                break;
            case "2":
                displayStudents();
                break;
            case "3":
                searchStudent();
                break;
            case "4":
                calculateAverage();
                break;
            case "5":
                sortByGradeDescending();
                break;
            case "6":
                removeStudent();
                break;
            case "0":
                System.out.println("Exiting Student Management System.");
                break;
            default:
                System.out.println("Invalid option. Choose 0-6.");
        }
    }

    private void run() {
        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();
            handleMenuEvent(choice);
            if ("0".equals(choice)) {
                running = false;
            }
        }
        scanner.close();
    }

    public static void main(String[] args) {
        new StudentManagementSystem().run();
    }
}
