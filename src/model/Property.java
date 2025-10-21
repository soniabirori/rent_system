
package model;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

/**
 *
 * @author Birori Sonia
 */


 @Entity
public class Property implements Serializable{
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)   
    private int property_id;
    private String location;
    private int rental_price;
    private String status;   
    private String property_type;

    public Property() {
    }

    public Property(int property_id) {
        this.property_id = property_id;
    }

    public Property(int property_id, String location, int rental_price, String status, String property_type) {
        this.property_id = property_id;
        this.location = location;
        this.rental_price = rental_price;
        this.status = status;
        this.property_type = property_type;
    }

    public int getProperty_id() {
        return property_id;
    }

    public void setProperty_id(int property_id) {
        this.property_id = property_id;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getRental_price() {
        return rental_price;
    }

    public void setRental_price(int rental_price) {
        this.rental_price = rental_price;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getProperty_type() {
        return property_type;
    }

    public void setProperty_type(String property_type) {
        this.property_type = property_type;
    }

   

    
    
}
