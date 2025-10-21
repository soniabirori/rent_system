package dao;

import model.Employee;
import org.hibernate.Session;
import org.hibernate.*;

import java.util.List;
/**
 *
 * @author Birori Sonia
 */
public class Employeedao {

  

    public Employee recordEmployee(Employee employeeObj)
    {
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            ss.save(employeeObj);
            ss.beginTransaction().commit();
            ss.close();
            return employeeObj;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
    
     public Employee checkifuserexist(String email) {
        try {
            Session session = HibernateUtil.getSessionFactory().openSession();
            String hql = "FROM Employee WHERE email = :email";
            Query query = session.createQuery(hql);
            query.setParameter("email", email);
            Employee emp = (Employee) query.uniqueResult();
            session.close();
            return emp;
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        }
    }

public Employee forgotPassword(String email, String newPassword) {
    Transaction transaction = null;
    try  {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Employee existingUser = checkifuserexist(email);
        if (existingUser != null) {
            transaction = session.beginTransaction();
            existingUser.setPassword(newPassword); 
            session.update(existingUser); 
            transaction.commit(); 
            return existingUser; 
        }
        return null;
    } catch (Exception e) {
        if (transaction != null) {
            transaction.rollback(); 
        }
        e.printStackTrace();
        return null;
    }
}
    public List<Employee> retrieveEmployees() {
        try  {
            Session session = HibernateUtil.getSessionFactory().openSession();
              List <Employee> theEmployee = session.createQuery("select emp from Employee emp ORDER BY userId ASC").list();
            session.close();
            return theEmployee;
            
    
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    
    
        public List<Employee> allEmployee()
    {
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            List <Employee> theEmployee = ss.createQuery("select emp from Employee emp").list();
            ss.close();
            return theEmployee;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
        
        
        

    public Employee updateEmployee(Employee employeeObj)
    {
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            ss.update(employeeObj);
            ss.beginTransaction().commit();
            ss.close();
            return employeeObj;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
    

   public Employee searchEmployee(Employee employeeObj)
    {
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Employee theUser = (Employee)ss.get(Employee.class,employeeObj.getUserId());
            ss.close();
            return theUser;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
   
   
   
    public Employee deleteEmployee(Employee employeeObj)
    {
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            ss.delete(employeeObj);
            ss.beginTransaction().commit();
            ss.close();
            return employeeObj;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    

public int getTotalEmployees() {
    try  {
        Session session = HibernateUtil.getSessionFactory().openSession();
        String hql = "SELECT COUNT(emp) FROM Employee emp";
        Query query = session.createQuery(hql);
        Long count = (Long) query.uniqueResult(); // Retrieve result as Long
        return count != null ? count.intValue() : 0; // Convert Long to int
    } catch (Exception e) {
        e.printStackTrace();
        return 0;
    }
}
}