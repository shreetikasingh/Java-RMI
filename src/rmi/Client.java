package rmi;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.List;
import java.util.Scanner;

public class Client {

    public static void main(String[] args) {

        try {

            // Connect to the RMI Registry
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);

            // Look up the remote service
            StudentService service = (StudentService) registry.lookup("StudentService");

            Scanner sc = new Scanner(System.in);

            while (true) {

                System.out.println("\n==================================");
                System.out.println(" STUDENT RESULT MANAGEMENT SYSTEM ");
                System.out.println("==================================");
                System.out.println("1. Search Student by Roll Number");
                System.out.println("2. Display All Students");
                System.out.println("3. Add New Student");
                System.out.println("4. Exit");
                System.out.print("Enter your choice: ");

                int choice = sc.nextInt();

                switch (choice) {

                    case 1:

                        System.out.print("Enter Roll Number: ");
                        int roll = sc.nextInt();

                        Student student = service.getStudentByRoll(roll);

                        if (student != null) {
                            System.out.println(student);
                        } else {
                            System.out.println("Student Not Found.");
                        }

                        break;

                    case 2:

                        List<Student> students = service.getAllStudents();

                        System.out.println("\n===== Student List =====");

                        for (Student s : students) {
                            System.out.println(s);
                            System.out.println("----------------------------");
                        }

                        break;

                    case 3:

                        System.out.print("Enter Roll Number: ");
                        int r = sc.nextInt();

                        sc.nextLine();

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Marks: ");
                        double marks = sc.nextDouble();

                        sc.nextLine();

                        System.out.print("Enter Grade: ");
                        String grade = sc.nextLine();

                        Student newStudent = new Student(r, name, marks, grade);

                        service.addStudent(newStudent);

                        System.out.println("Student Added Successfully!");

                        break;

                    case 4:

                        System.out.println("Thank You!");
                        sc.close();
                        System.exit(0);

                    default:

                        System.out.println("Invalid Choice.");

                }

            }

        } catch (Exception e) {

            System.out.println("Client Error: " + e.getMessage());
            e.printStackTrace();

        }

    }

}