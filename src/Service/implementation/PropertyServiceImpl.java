package service.implementation;

import dao.Propertydao;
import model.Property;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;
import service.PropertyService;

/**
 *
 * @author Birori Sonia
 */
public class PropertyServiceImpl extends UnicastRemoteObject implements PropertyService {

    private final Propertydao dao = new Propertydao();

    public PropertyServiceImpl() throws RemoteException {
        super();
    }

    @Override
    public Property registerProperty(Property property) throws RemoteException {
        return dao.registerProperty(property);
    }

    @Override
    public List<Property> retrieveProperties() throws RemoteException {
        return dao.retrieveProperties();
    }

    @Override
    public Property updateProperty(Property property) throws RemoteException {
        return dao.updateProperty(property);
    }

    @Override
    public Property searchProperty(Property propObj) throws RemoteException {
        return dao.searchProperty(propObj);
    }

    @Override
    public Property deleteProperty(Property prop) throws RemoteException {
        return dao.deleteProperty(prop);
    }

    @Override
    public int getMaxId() throws RemoteException {
        return dao.getMaxId();
    }

    @Override
    public int rowcount() throws RemoteException {
        return dao.rowcount();
    }

    @Override
    public List<Property> retrieveAvailableProperties() throws RemoteException {
        return dao.retrieveAvailableProperties();
    }

    @Override
    public boolean updatePropertyStatus(int propertyId, String status) throws RemoteException {
       return dao.updatePropertyStatus(propertyId, status);
    }
}