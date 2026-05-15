package main;

import java.util.ArrayList;
import java.util.Scanner;

import model.Person;
import model.Student;
import model.Teacher;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        ArrayList<Person> people = new ArrayList<>();

        try {

            // Student input
            System.out.print("Enter student name: ");
            String sName = input.nextLine();

            System.out.print("Enter student age: ");
            int sAge = input.nextInt();
            input.nextLine();

            System.out.print("Enter department: ");
            String dept = input.nextLine();

            Student student = new Student(sName, sAge, dept);

            // Teacher input
            System.out.print("Enter teacher name: ");
            String tName = input.nextLine();

            System.out.print("Enter teacher age: ");
            int tAge = input.nextInt();
            input.nextLine();

            System.out.print("Enter course: ");
            String course = input.nextLine();

            Teacher teacher = new Teacher(tName, tAge, course);

            // Polymorphism
            people.add(student);
            people.add(teacher);

            // Display information
            System.out.println("\n--- Information ---");

            for (Person p : people) {
                p.displayInfo();
                System.out.println();
            }

        } catch (Exception e) {

            System.out.println("Invalid input!");
        }

        input.close();
    }
}