package dao;

import model.Property;
import org.hibernate.Session;
import org.hibernate.*;


import java.util.List;
/**
 *
 * @author Birori Sonia
 */
public class Propertydao {

    // Save Property
    public Property registerProperty(Property property) {
        Transaction transaction = null;
        try {
            Session session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            session.save(property);
            transaction.commit();
            return property;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return null;
        }
    }

    public boolean updatePropertyStatus(int propertyId, String status) {
    Transaction transaction = null;
    try  {
        Session session = HibernateUtil.getSessionFactory().openSession();
        // Begin transaction
        transaction = session.beginTransaction();

        // HQL query to update property status
        String hql = "UPDATE Property SET status = :status WHERE property_id = :propertyId";
        Query query = session.createQuery(hql);
        query.setParameter("status", status);
        query.setParameter("propertyId", propertyId);

        // Execute the query
        int rowsAffected = query.executeUpdate();

        // Commit transaction
        transaction.commit();

        // Return true if the update was successful, else false
        return rowsAffected > 0;
    } catch (Exception e) {
        if (transaction != null) {
            transaction.rollback(); // Roll back transaction in case of error
        }
        e.printStackTrace();
        return false;
    }
}
    // Retrieve All Properties
    public List<Property> retrieveProperties() {
        try {
            Session session = HibernateUtil.getSessionFactory().openSession();
            
            List <Property> pr = session.createQuery("select p from Property p ORDER BY property_id ASC").list();
            session.close();
            return pr;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    
    
    
        // Retrieve All available Properties
    public List<Property> retrieveAvailableProperties() {
        try {
            Session session = HibernateUtil.getSessionFactory().openSession();
            
            List <Property> pr = session.createQuery("SELECT prop FROM Property prop WHERE prop.status = 'Available' ORDER BY prop.property_id ASC").list();
            session.close();
            return pr;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    
    // Update Property
    public Property updateProperty(Property property) {
        Transaction transaction = null;
        try  {
            Session session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            session.update(property);
            transaction.commit();
            return property;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return null;
        }
    }

   
        // Search Property 
    public Property searchProperty(Property propObj)
    {
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Property prop = (Property)ss.get(Property.class,propObj.getProperty_id());
            ss.close();
            return prop;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    

    
    // Delete Property
   public Property deleteProperty(Property prop)
    {
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            ss.delete(prop);
            ss.beginTransaction().commit();
            ss.close();
            return prop;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
    
    
   
    
public int getMaxId() {
    Transaction transaction = null;
    try  {
        Session session = HibernateUtil.getSessionFactory().openSession();
        // Begin transaction (optional for a read-only operation)
        transaction = session.beginTransaction();

        // HQL query to get the maximum property_id
        String hql = "SELECT MAX(property_id) FROM Property";
        Query query = session.createQuery(hql);

        // Retrieve the maximum property ID
        Long maxId = (Long) query.uniqueResult();

        // Commit transaction
        transaction.commit();

        // Return maxId + 1 or default to 1 if null
        return maxId != null ? maxId.intValue() + 1 : 1;

    } catch (Exception e) {
        if (transaction != null) {
            transaction.rollback(); // Roll back in case of an error
        }
        e.printStackTrace();
        return 1; // Default to 1 if an error occurs
    }
}

    
    // Count All Rows
    public int rowcount() {
          try  {
        Session session = HibernateUtil.getSessionFactory().openSession();
      String hql = "SELECT COUNT(prop) FROM Property prop";
         Query query = session.createQuery(hql);
        Long count = (Long) query.uniqueResult(); // Retrieve result as Long
        return count != null ? count.intValue() : 0; // Convert Long to int
    } catch (Exception e) {
        e.printStackTrace();
        return 0;
    }
}
    

}