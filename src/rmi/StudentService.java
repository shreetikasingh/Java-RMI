package rmi;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface StudentService extends Remote {

    // Search student by roll number
    Student getStudentByRoll(int rollNo) throws RemoteException;

    // Display all students
    List<Student> getAllStudents() throws RemoteException;

    // Add a new student
    void addStudent(Student student) throws RemoteException;
}