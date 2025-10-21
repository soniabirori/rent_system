package Service.implementation;


import dao.PropertyRentalsdao;
import model.PropertyRentals;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;
import service.PropertyRentalsService;

/**
 *
 * @author Birori Sonia
 */
public class PropertyRentalsServiceImpl extends UnicastRemoteObject implements PropertyRentalsService {

    private final PropertyRentalsdao dao = new PropertyRentalsdao();

    public PropertyRentalsServiceImpl() throws RemoteException {
        super();
    }

    @Override
    public PropertyRentals registerPropertyRental(PropertyRentals propertyRental) throws RemoteException {
        return dao.registerPropertyRental(propertyRental);
    }

    @Override
    public List<PropertyRentals> retrievePropertyRentals() throws RemoteException {
        return dao.retrievePropertyRentals();
    }

    @Override
    public PropertyRentals updatePropertyRental(PropertyRentals propertyRental) throws RemoteException {
        return dao.updatePropertyRental(propertyRental);
    }

    @Override
    public PropertyRentals searchPropertyRental(PropertyRentals proprentObj) throws RemoteException {
        return dao.searchPropertyRental(proprentObj);
    }

    @Override
    public PropertyRentals deletePropertyRental(PropertyRentals proprent) throws RemoteException {
        return dao.deletePropertyRental(proprent);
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
    public int getTotalPaymentForHouse() throws RemoteException {
        return dao.getTotalPaymentForHouse();
    }

    @Override
    public int getTotalPaymentForApartment() throws RemoteException {
        return dao.getTotalPaymentForApartment();
    }
}