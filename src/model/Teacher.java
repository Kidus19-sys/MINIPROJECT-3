package model;

public class Teacher extends Person {

    private String course;

    public Teacher(String name, int age, String course) {
        super(name, age);
        this.course = course;
    }

    @Override
    public void displayInfo() {

        System.out.println("Teacher Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Course: " + course);
    }
}