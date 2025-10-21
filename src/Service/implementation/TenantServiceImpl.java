package Service.implementation;

import dao.Tenantdao;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;
import model.Tenant;
import service.TenantService;

/**
 *
 * @author Birori Sonia
 */
public class TenantServiceImpl extends UnicastRemoteObject implements TenantService {

 private final Tenantdao dao = new Tenantdao();

    public TenantServiceImpl() throws RemoteException {
        super();
    }



    @Override
    public Tenant registerTenant(Tenant tenant) throws RemoteException {
        return dao.registerTenant(tenant);
    }
       @Override
    public List<Tenant> retrieveTenants() throws RemoteException {
        return dao.retrieveTenants();
    }

    @Override
    public Tenant updateTenant(Tenant tenant) throws RemoteException {
        return dao.updateTenant(tenant);
    }

    @Override
    public Tenant searchTenant(Tenant tObj) throws RemoteException {
        return dao.searchTenant(tObj);
    }

    @Override
    public Tenant deleteTenant(Tenant t) throws RemoteException {
        return dao.deleteTenant(t);
    }

    @Override
    public int getMaxId() throws RemoteException {
        return dao.getMaxId();
    }

    @Override
    public int rowcount() throws RemoteException {
        return dao.rowcount();
    }

}