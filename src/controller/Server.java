package controller;

import java.rmi.registry.*;
import service.implementation.PropertyServiceImpl;
import Service.implementation.PropertyRentalsServiceImpl;
import Service.implementation.EmployeeServiceImpl;
import Service.implementation.TenantServiceImpl;

/**
 *
 * @author Birori Sonia
 */
public class Server {

    public static void main(String[] args) {
        try {
            // Set up the RMI server
            System.setProperty("java.rmi.server.hostname", "127.0.0.1");
            Registry registry = LocateRegistry.createRegistry(6000);

            // Binding service implementations to registry
    
            registry.rebind("employeecall", new EmployeeServiceImpl());
            registry.rebind("tenantcall", new TenantServiceImpl());
            registry.rebind("propertycall", new PropertyServiceImpl());
            registry.rebind("propertyrentalscall", new PropertyRentalsServiceImpl());

            System.out.println("Server is running on port 6000");
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}