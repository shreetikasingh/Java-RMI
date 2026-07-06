package rmi;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Server {

    public static void main(String[] args) {

        try {

            // Create the remote object
            StudentService service = new StudentServiceImpl();

            // Start RMI Registry on port 1099
            Registry registry = LocateRegistry.createRegistry(1099);

            // Bind the remote object with the name "StudentService"
            registry.rebind("StudentService", service);

            System.out.println("======================================");
            System.out.println(" Student Result RMI Server Started");
            System.out.println(" Port : 1099");
            System.out.println(" Service Name : StudentService");
            System.out.println("======================================");

        } catch (Exception e) {
            System.out.println("Server Error: " + e.getMessage());
            e.printStackTrace();
        }

    }
}