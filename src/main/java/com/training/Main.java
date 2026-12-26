package com.training;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.training.config.AppConfig;
import com.training.model.Student;
import com.training.service.StudentService;

public class Main {

    public static void main(String[] args) {

        try (AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);
             Scanner scanner = new Scanner(System.in)) {

            StudentService service = context.getBean(StudentService.class);

            int choice;

            do {
                System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
                System.out.println("1. Add Student");
                System.out.println("2. View All Students");
                System.out.println("3. Search Student");
                System.out.println("4. Update Student");
                System.out.println("5. Delete Student");
                System.out.println("6. Exit");
                System.out.print("Enter your choice: ");

                choice = Integer.parseInt(scanner.nextLine());

                try {
                    switch (choice) {

                        case 1:
                            System.out.print("Enter Student ID: ");
                            int id = Integer.parseInt(scanner.nextLine());

                            System.out.print("Enter Full Name: ");
                            String name = scanner.nextLine();

                            System.out.print("Enter Email: ");
                            String email = scanner.nextLine();

                            System.out.print("Enter Course: ");
                            String course = scanner.nextLine();

                            System.out.print("Enter Age: ");
                            int age = Integer.parseInt(scanner.nextLine());

                            Student student =
                                    new Student(id, name, email, course, age);

                            service.registerStudent(student);
                            break;

                        case 2:
                            List<Student> students = service.getAllStudents();

                            System.out.println("\n--- Student Records ---");

                            if (students.isEmpty()) {
                                System.out.println("No students found.");
                            } else {
                                for (Student s : students) {
                                    System.out.println(s);
                                }
                            }
                            break;

                        case 3:
                            System.out.print("Enter Student ID to search: ");
                            int searchId =
                                    Integer.parseInt(scanner.nextLine());

                            Optional<Student> result =
                                    service.getStudentById(searchId);

                            if (result.isPresent()) {
                                System.out.println("Student Found:");
                                System.out.println(result.get());
                            } else {
                                System.out.println("Student not found.");
                            }
                            break;

                        case 4:
                            System.out.print("Enter Student ID to update: ");
                            int updateId =
                                    Integer.parseInt(scanner.nextLine());

                            Optional<Student> existing =
                                    service.getStudentById(updateId);

                            if (existing.isPresent()) {

                                System.out.print("Enter New Full Name: ");
                                String newName = scanner.nextLine();

                                System.out.print("Enter New Email: ");
                                String newEmail = scanner.nextLine();

                                System.out.print("Enter New Course: ");
                                String newCourse = scanner.nextLine();

                                System.out.print("Enter New Age: ");
                                int newAge =
                                        Integer.parseInt(scanner.nextLine());

                                Student updated =
                                        new Student(updateId, newName,
                                                newEmail, newCourse, newAge);

                                if (service.updateStudent(updated)) {
                                    System.out.println(
                                            "Student updated successfully!");
                                } else {
                                    System.out.println("Update failed.");
                                }

                            } else {
                                System.out.println("Student not found.");
                            }
                            break;

                        case 5:
                            System.out.print("Enter Student ID to delete: ");
                            int deleteId =
                                    Integer.parseInt(scanner.nextLine());

                            if (service.deleteStudent(deleteId)) {
                                System.out.println(
                                        "Student deleted successfully!");
                            } else {
                                System.out.println("Student not found.");
                            }
                            break;

                        case 6:
                            System.out.println(
                                    "Thank you for using Student Management System!");
                            break;

                        default:
                            System.out.println("Invalid choice. Try again.");
                    }

                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid number.");
                } catch (IllegalArgumentException e) {
                    System.out.println("Validation Error: " + e.getMessage());
                }

            } while (choice != 6);
        }
    }
}