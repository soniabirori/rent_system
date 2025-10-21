package service;

import model.Employee;
import java.rmi.*;
import java.util.*;

/**
 *
 * @author Birori Sonia
 */
public interface EmployeeService extends Remote {
    Employee recordEmployee(Employee employeeObj) throws RemoteException;
    Employee updateEmployee(Employee employeeObj) throws RemoteException;
    Employee deleteEmployee(Employee employeeObj) throws RemoteException;
    Employee searchEmployee(Employee employeeObj) throws RemoteException;
    List<Employee> allEmployee() throws RemoteException;
    Employee checkifuserexist(String email) throws RemoteException;
    Employee forgotPassword(String email, String newPassword) throws RemoteException;
    List<Employee> retrieveEmployees() throws RemoteException;
    int getTotalEmployees() throws RemoteException;
}