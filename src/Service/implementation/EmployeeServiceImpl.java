package Service.implementation;

import dao.Employeedao;
import model.Employee;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;
import service.EmployeeService;


/**
 *
 * @author Birori Sonia
 */
public class EmployeeServiceImpl extends UnicastRemoteObject implements EmployeeService {

    private final Employeedao dao = new Employeedao();

    public EmployeeServiceImpl() throws RemoteException {
        super();
    }
    
    @Override
    public Employee recordEmployee(Employee employeeObj) throws RemoteException {
        return dao.recordEmployee(employeeObj);
    }

    @Override
    public Employee updateEmployee(Employee employeeObj) throws RemoteException {
        return dao.updateEmployee(employeeObj);
    }

    @Override
    public Employee deleteEmployee(Employee employeeObj) throws RemoteException {
        return dao.deleteEmployee(employeeObj);
    }

    @Override
    public Employee searchEmployee(Employee employeeObj) throws RemoteException {
        return dao.searchEmployee(employeeObj);
    }

    @Override
    public List<Employee> allEmployee() throws RemoteException {
        return dao.allEmployee();
    }

    @Override
    public Employee checkifuserexist(String email) throws RemoteException {
        return dao.checkifuserexist(email);
    }

    @Override
    public Employee forgotPassword(String email, String newPassword) throws RemoteException {
        return dao.forgotPassword(email, newPassword);
    }

    @Override
    public List<Employee> retrieveEmployees() throws RemoteException {
        return dao.retrieveEmployees();
    }

    @Override
    public int getTotalEmployees() throws RemoteException {
        return dao.getTotalEmployees();
    }

}