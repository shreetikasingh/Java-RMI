package rmi;

import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;

public class StudentServiceImpl extends UnicastRemoteObject implements StudentService {

    private HashMap<Integer, Student> students;

    // Constructor
    public StudentServiceImpl() throws RemoteException {
        super();

        students = new HashMap<>();

        // Sample student records
        students.put(101, new Student(101, "Ram", 88.5, "A"));
        students.put(102, new Student(102, "Sita", 92.0, "A+"));
        students.put(103, new Student(103, "Hari", 66.5, "B"));
        students.put(104, new Student(104, "Priya", 76.5, "B+"));
    }

    // Search student by roll number
    @Override
    public Student getStudentByRoll(int rollNo) throws RemoteException {
        return students.get(rollNo);
    }

    // Display all students
    @Override
    public List<Student> getAllStudents() throws RemoteException {
        return new ArrayList<>(students.values());
    }

    // Add new student
    @Override
    public void addStudent(Student student) throws RemoteException {
        students.put(student.getRollNo(), student);
        System.out.println("Student Added: " + student.getName());
    }
}
