import java.util.ArrayList;

import java.util.Scanner;

import java.util.InputMismatchException;

public class EnrollmentSystem {

    private static ArrayList<Student> studentList = new ArrayList<>();

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        int choice = -1;

        System.out.println("--- Student Enrollment System ---");

        while (choice != 0) {

            try {

                System.out.println("\n1. Register Student");

                System.out.println("2. View All Students");

                System.out.println("3. Search Student (by ID)");

                System.out.println("4. Update Student Course");

                System.out.println("5. Remove Student");

                System.out.println("0. Exit");

                System.out.print("Select an option: ");

                choice = scanner.nextInt();

                scanner.nextLine();

                switch (choice) {

                    case 1: registerStudent(); break;

                    case 2: viewStudents(); break;

                    case 3: searchStudent(); break;

                    case 4: updateStudent(); break;

                    case 5: removeStudent(); break;

                    case 0: System.out.println("Exiting System..."); break;

                    default: System.out.println("Invalid choice! Try again.");

                }

            } catch (InputMismatchException e) {

                System.out.println("Error: Please enter a valid number for menu selection.");

                scanner.nextLine();

            }

        }

    }

    public static void registerStudent() {

        try {

            System.out.print("Enter Student ID: ");

            String id = scanner.nextLine();

            System.out.print("Enter Name: ");

            String name = scanner.nextLine();

            System.out.print("Enter Age: ");

            int age = scanner.nextInt();

            scanner.nextLine();

            System.out.print("Enter Course: ");

            String course = scanner.nextLine();



            studentList.add(new Student(id, name, age, course));

            System.out.println("Student Registered Successfully!");

        } catch (InputMismatchException e) {

            System.out.println("Invalid Input! Age must be a number.");

            scanner.nextLine();

        }

    }

    public static void viewStudents() {

        if (studentList.isEmpty()) {

            System.out.println("No students enrolled yet.");

        } else {

            for (Student s : studentList) {

                s.displayStudent();

            }

        }

    }

    public static void searchStudent() {

        System.out.print("Enter ID to search: ");

        String searchId = scanner.nextLine();

        boolean found = false;

        for (Student s : studentList) {

            if (s.id.equalsIgnoreCase(searchId)) {

                s.displayStudent();

                found = true;

                break;

            }

        }

        if (!found) System.out.println("Student not found.");

    }

    public static void updateStudent() {

        System.out.print("Enter Student ID to update course: ");

        String upId = scanner.nextLine();

        for (Student s : studentList) {

            if (s.id.equalsIgnoreCase(upId)) {

                System.out.print("Enter New Course: ");

                s.course = scanner.nextLine();

                System.out.println("Course updated!");

                return;

            }

        }

        System.out.println("ID not found.");

    }

    public static void removeStudent() {

        System.out.print("Enter Student ID to remove: ");

        String remId = scanner.nextLine();

        for (int i = 0; i < studentList.size(); i++) {

            if (studentList.get(i).id.equalsIgnoreCase(remId)) {

                studentList.remove(i);

                System.out.println("Student removed successfully.");

                return;

            }

        }

        System.out.println("ID not found.");

    }

}


