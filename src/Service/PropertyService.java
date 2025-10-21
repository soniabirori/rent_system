package service;

import model.Property;
import java.rmi.*;
import java.util.*;

/**
 *
 * @author Birori Sonia
 */
public interface PropertyService extends Remote {
    Property registerProperty(Property property) throws RemoteException;
    List<Property> retrieveProperties() throws RemoteException;
    Property updateProperty(Property property) throws RemoteException;
    Property searchProperty(Property propObj) throws RemoteException;
    Property deleteProperty(Property prop) throws RemoteException;
    int getMaxId() throws RemoteException;
    int rowcount() throws RemoteException;
    List<Property> retrieveAvailableProperties() throws RemoteException;
    boolean updatePropertyStatus(int propertyId, String status) throws RemoteException;
}
