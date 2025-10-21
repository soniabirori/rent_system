package dao;

import model.Tenant;
import org.hibernate.Session;
import org.hibernate.*;


import java.util.List;
/**
 *
 * @author Birori Sonia
 */
public class Tenantdao {

    // Save Tenant
    public Tenant registerTenant(Tenant tenant) {
        Transaction transaction = null;
        try {
            Session session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            session.save(tenant);
            transaction.commit();
            return tenant;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return null;
        }
    }

    
        // Retrieve All Tenants
        public List<Tenant> retrieveTenants() {
        try {
            Session session = HibernateUtil.getSessionFactory().openSession();
            
            List <Tenant> pr = session.createQuery("SELECT t FROM Tenant t ORDER BY tenant_id ASC").list();
            session.close();
            return pr;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }


        
        
        

    // Update Tenant
    public Tenant updateTenant(Tenant tenant) {
        Transaction transaction = null;
        try {
            Session session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();
            session.update(tenant);
            transaction.commit();
            return tenant;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return null;
        }
    }

    
    
        // Search Tenant 
     public Tenant searchTenant(Tenant tObj)
    {
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Tenant prop = (Tenant)ss.get(Tenant.class,tObj.getTenant_id());
            ss.close();
            return prop;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    

         // Delete Tenant
   public Tenant deleteTenant(Tenant t)
    {
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            ss.delete(t);
            ss.beginTransaction().commit();
            ss.close();
            return t;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
    
   
   
       // Get Max ID
public int getMaxId() {
    try  {
        Session session = HibernateUtil.getSessionFactory().openSession();
  String hql = "SELECT MAX(tenant_id) FROM Tenant";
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
        String hql = "SELECT COUNT(t) FROM Tenant t";
         Query query = session.createQuery(hql);
        Long count = (Long) query.uniqueResult(); // Retrieve result as Long
        return count != null ? count.intValue() : 0; // Convert Long to int
    } catch (Exception e) {
        e.printStackTrace();
        return 0;
    }
}
   

}