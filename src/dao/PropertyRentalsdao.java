package dao;

import model.PropertyRentals;
import org.hibernate.Session;
import org.hibernate.*;

import java.util.List;
/**
 *
 * @author Birori Sonia
 */
public class PropertyRentalsdao {

    // Save PropertyRental
    public PropertyRentals registerPropertyRental(PropertyRentals propertyRental) {
        Transaction transaction = null;
        try  {
            Session session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            session.save(propertyRental);
            transaction.commit();
            return propertyRental;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return null;
        }
    }

    // Retrieve All PropertyRentals
    public List<PropertyRentals> retrievePropertyRentals() {
        try {
            Session session = HibernateUtil.getSessionFactory().openSession();
        
           List <PropertyRentals> pr = session.createQuery("select proprent from PropertyRentals proprent ORDER BY property_rentals_id ASC").list();
            session.close();
            return pr;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }    
    
    
    
    
    // Update PropertyRental
    public PropertyRentals updatePropertyRental(PropertyRentals propertyRental) {
        Transaction transaction = null;
        try  {
            Session session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            session.update(propertyRental);
            transaction.commit();
            return propertyRental;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return null;
        }
    }

    
    
       public PropertyRentals searchPropertyRental(PropertyRentals proprentObj)
    {
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            PropertyRentals prop = (PropertyRentals)ss.get(PropertyRentals.class,proprentObj.getProperty_rentals_id());
            ss.close();
            return prop;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    

           // Delete PropertyRental
      public PropertyRentals deletePropertyRental(PropertyRentals proprent)
    {
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            ss.delete(proprent);
            ss.beginTransaction().commit();
            ss.close();
            return proprent;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    

    
    

    // Get Max ID
public int getMaxId() {
    try  {
        Session session = HibernateUtil.getSessionFactory().openSession();
        String hql = "SELECT MAX(property_rentals_id) FROM PropertyRentals"; 
        Query query = session.createQuery(hql);
        Long maxId = (Long) query.uniqueResult(); // Retrieve result as Long
        return maxId != null ? maxId.intValue() + 1 : 1; // Convert Long to int and handle null
    } catch (Exception e) {
        e.printStackTrace(); // Log the exception
        return 1; // Default to 1 if an error occurs or no rows exist
    }
}
    
    

    
       
    
    
    // Count All Rows
    public int rowcount() {
          try  {
        Session session = HibernateUtil.getSessionFactory().openSession();
            String hql = "SELECT COUNT(proprent) FROM PropertyRentals proprent";
         Query query = session.createQuery(hql);
        Long count = (Long) query.uniqueResult(); // Retrieve result as Long
        return count != null ? count.intValue() : 0; // Convert Long to int
    } catch (Exception e) {
        e.printStackTrace();
        return 0;
    }
}
    
    

    // Total Revenue for Houses
    public int getTotalPaymentForHouse() {
        try  {
            Session session = HibernateUtil.getSessionFactory().openSession();
            String hql = "SELECT SUM(total_payment) FROM PropertyRentals WHERE property_type = 'House'";
            Query query = session.createQuery(hql);
        Long sum = (Long) query.uniqueResult(); // Retrieve result as Long
            return sum != null ? sum.intValue() : 0;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    // Total Revenue for Apartments
    public int getTotalPaymentForApartment() {
        try  {
            Session session = HibernateUtil.getSessionFactory().openSession();
            String hql = "SELECT SUM(total_payment) FROM PropertyRentals WHERE property_type = 'Apartment'";
           Query query = session.createQuery(hql);
        Long sum = (Long) query.uniqueResult(); // Retrieve result as Long
            return sum != null ? sum.intValue() : 0;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
}