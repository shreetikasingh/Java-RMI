package rmi;

import java.io.Serializable;

public class Student implements Serializable {

    private int rollNo;
    private String name;
    private double marks;
    private String grade;

    // Constructor
    public Student(int rollNo, String name, double marks, String grade) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
        this.grade = grade;
    }

    // Getter methods
    public int getRollNo() {
        return rollNo;
    }

    public String getName() {
        return name;
    }

    public double getMarks() {
        return marks;
    }

    public String getGrade() {
        return grade;
    }

    // Display student details
    @Override
    public String toString() {
        return "\n----- Student Details -----"
                + "\nRoll No : " + rollNo
                + "\nName    : " + name
                + "\nMarks   : " + marks
                + "\nGrade   : " + grade;
    }
}
