
package model;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

/**
 *
 * @author Birori Sonia
 */


@Entity
public class PropertyRentals implements Serializable{
    @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)   
    private int property_rentals_id;
    private String property_type;
    private int price_per_month;   
    @Temporal(TemporalType.DATE) 
    private Date renting_date;
    private int renting_period;
    private int total_payment;

    
    @ManyToOne
    @JoinColumn(name= "tenantId")
    private Tenant tenant;

    public PropertyRentals() {
    }

    public PropertyRentals(int property_rentals_id) {
        this.property_rentals_id = property_rentals_id;
    }

    public PropertyRentals(int property_rentals_id, String property_type, int price_per_month, Date renting_date, int renting_period, int total_payment, Tenant tenant) {
        this.property_rentals_id = property_rentals_id;
        this.property_type = property_type;
        this.price_per_month = price_per_month;
        this.renting_date = renting_date;
        this.renting_period = renting_period;
        this.total_payment = total_payment;
        this.tenant = tenant;
    }

    public int getProperty_rentals_id() {
        return property_rentals_id;
    }

    public void setProperty_rentals_id(int property_rentals_id) {
        this.property_rentals_id = property_rentals_id;
    }

    public String getProperty_type() {
        return property_type;
    }

    public void setProperty_type(String property_type) {
        this.property_type = property_type;
    }

    public int getPrice_per_month() {
        return price_per_month;
    }

    public void setPrice_per_month(int price_per_month) {
        this.price_per_month = price_per_month;
    }

    public Date getRenting_date() {
        return renting_date;
    }

    public void setRenting_date(Date renting_date) {
        this.renting_date = renting_date;
    }

    public int getRenting_period() {
        return renting_period;
    }

    public void setRenting_period(int renting_period) {
        this.renting_period = renting_period;
    }

    public int getTotal_payment() {
        return total_payment;
    }

    public void setTotal_payment(int total_payment) {
        this.total_payment = total_payment;
    }

    public Tenant getTenant() {
        return tenant;
    }

    public void setTenant(Tenant tenant) {
        this.tenant = tenant;
    }
    
    
}
