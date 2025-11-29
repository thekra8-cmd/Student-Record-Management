package studentrecordsystem;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        StudentManager manager = new StudentManager();
        FileHandler fileHandler = new FileHandler();

        AutoSaveTask autoSave = new AutoSaveTask(manager, fileHandler);
        Thread autoSaveThread = new Thread(autoSave);
        autoSaveThread.start();

        while (true) {
            System.out.println("\n===== Student Record Management System =====");
            System.out.println("1. Add New Student");
            System.out.println("2. Delete Student");
            System.out.println("3. Update Student");
            System.out.println("4. Search for Student");
            System.out.println("5. Display All Students");
            System.out.println("6. Save Data to File");
            System.out.println("7. Load Data from File");
            System.out.println("8. Generate GPA Report");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");

            int choice = input.nextInt();
            input.nextLine(); // clear line

            switch (choice) {

                case 1:
                    System.out.print("Enter Student ID: ");
                    String id = input.nextLine();

                    System.out.print("First Name: ");
                    String first = input.nextLine();

                    System.out.print("Last Name: ");
                    String last = input.nextLine();

                    System.out.print("GPA: ");
                    double gpa = input.nextDouble();
                    input.nextLine();

                    System.out.print("Department: ");
                    String dept = input.nextLine();

                    System.out.print("Academic Year: ");
                    int year = input.nextInt();
                    input.nextLine();

                    Student newStudent = new Student(id, first, last, gpa, dept, year);
                    manager.addStudent(newStudent);

                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    System.out.print("Enter Student ID to delete: ");
                    String deleteId = input.nextLine();

                    boolean removed = manager.removeStudent(deleteId);

                    if (removed) {
                        System.out.println("Student deleted.");
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter Student ID to update: ");
                    String updateId = input.nextLine();

                    Student oldStudent = manager.findStudent(updateId);

                    if (oldStudent == null) {
                        System.out.println("Student not found.");
                        break;
                    }

                    System.out.print("New First Name: ");
                    String f = input.nextLine();

                    System.out.print("New Last Name: ");
                    String l = input.nextLine();

                    System.out.print("New GPA: ");
                    double g = input.nextDouble();
                    input.nextLine();

                    System.out.print("New Department: ");
                    String d = input.nextLine();

                    System.out.print("New Academic Year: ");
                    int y = input.nextInt();
                    input.nextLine();

                    Student updated = new Student(updateId, f, l, g, d, y);
                    manager.updateStudent(updateId, updated);

                    System.out.println("Student updated successfully.");
                    break;

                case 4:
                    System.out.print("Enter Student ID: ");
                    String searchId = input.nextLine();

                    Student found = manager.findStudent(searchId);

                    if (found != null) {
                        System.out.println("Student found: " + found);
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 5:
                    System.out.println("\n===== All Students =====");
                    for (Student s : manager.getAllStudents()) {
                        System.out.println(s);
                    }
                    break;

                case 6:
                    try {
                        fileHandler.saveToFile(manager, "students.csv");
                        System.out.println("Data saved to students.csv");
                    } catch (Exception e) {
                        System.out.println("Error saving file.");
                    }
                    break;

                case 7:
                    try {
                        fileHandler.loadFromFile(manager, "students.csv");
                        System.out.println("Data loaded successfully.");
                    } catch (Exception e) {
                        System.out.println("Error loading file.");
                    }
                    break;

                case 8:
                    Thread reportThread = new Thread(new ReportTask(manager));
                    reportThread.start();
                    break;
                case 9:
                    System.out.println("Exiting system... Goodbye!");
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
