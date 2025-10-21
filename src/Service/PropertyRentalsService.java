package service;

import model.PropertyRentals;
import java.rmi.*;
import java.util.*;

/**
 *
 * @author Birori Sonia
 */
public interface PropertyRentalsService extends Remote {
    PropertyRentals registerPropertyRental(PropertyRentals propertyRental) throws RemoteException;
    List<PropertyRentals> retrievePropertyRentals() throws RemoteException;
    PropertyRentals updatePropertyRental(PropertyRentals propertyRental) throws RemoteException;
    PropertyRentals searchPropertyRental(PropertyRentals proprentObj) throws RemoteException;
    PropertyRentals deletePropertyRental(PropertyRentals proprent) throws RemoteException;
    int getMaxId() throws RemoteException;
    int rowcount() throws RemoteException;
    int getTotalPaymentForHouse() throws RemoteException;
    int getTotalPaymentForApartment() throws RemoteException;
}