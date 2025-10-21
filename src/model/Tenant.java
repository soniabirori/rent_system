
package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;

/**
 *
 * @author Birori Sonia
 */


 @Entity
public class Tenant implements Serializable{
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)   
    private int tenant_id;
    private String names;
    private String gender;
    private String email_address;   
    private String phone_number;
    
    
   @OneToMany(mappedBy = "tenant")
    List<PropertyRentals> propertyrentals = new ArrayList<>(); 

    public Tenant() {
    }

    public Tenant(int tenant_id) {
        this.tenant_id = tenant_id;
    }

    public Tenant(int tenant_id, String names, String gender, String email_address, String phone_number) {
        this.tenant_id = tenant_id;
        this.names = names;
        this.gender = gender;
        this.email_address = email_address;
        this.phone_number = phone_number;
    }

    public int getTenant_id() {
        return tenant_id;
    }

    public void setTenant_id(int tenant_id) {
        this.tenant_id = tenant_id;
    }

    public String getNames() {
        return names;
    }

    public void setNames(String names) {
        this.names = names;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getEmail_address() {
        return email_address;
    }

    public void setEmail_address(String email_address) {
        this.email_address = email_address;
    }

    public String getPhone_number() {
        return phone_number;
    }

    public void setPhone_number(String phone_number) {
        this.phone_number = phone_number;
    }

    public List<PropertyRentals> getPropertyrentals() {
        return propertyrentals;
    }

    public void setPropertyrentals(List<PropertyRentals> propertyrentals) {
        this.propertyrentals = propertyrentals;
    }
  
    
    
}
