package university;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== UNIVERSITY SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Show Students");
            System.out.println("3. Add Teacher");
            System.out.println("4. Show Teachers");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = input.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Student ID: ");
                    int sid = input.nextInt();
                    input.nextLine();

                    System.out.print("Enter Student Name: ");
                    String sname = input.nextLine();

                    System.out.print("Enter Department: ");
                    String sdep = input.nextLine();

                    System.out.print("Enter Section: ");
                    String sec = input.nextLine();

                    System.out.print("Enter Year: ");
                    int year = input.nextInt();

                    Student.addStudent(sid, sname, sdep, sec, year);
                    break;

                case 2:
                    Student.showStudents();
                    break;

                case 3:
                    System.out.print("Enter Teacher ID: ");
                    int tid = input.nextInt();
                    input.nextLine();

                    System.out.print("Enter Teacher Name: ");
                    String tname = input.nextLine();

                    System.out.print("Enter Department: ");
                    String tdep = input.nextLine();

                    Teacher.addTeacher(tid, tname, tdep);
                    break;

                case 4:
                    Teacher.showTeachers();
                    break;

                case 5:
                    System.out.println("Program Ended. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 5);

        input.close();
    }
}