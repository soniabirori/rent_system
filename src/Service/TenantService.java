package service;

import model.Tenant;
import java.rmi.*;
import java.util.*;

/**
 *
 * @author Birori Sonia
 */
public interface TenantService extends Remote {
    Tenant registerTenant(Tenant tenant) throws RemoteException;
    List<Tenant> retrieveTenants() throws RemoteException;
    Tenant updateTenant(Tenant tenant) throws RemoteException;
    Tenant searchTenant(Tenant tObj) throws RemoteException;
    Tenant deleteTenant(Tenant t) throws RemoteException;
    int getMaxId() throws RemoteException;
    int rowcount() throws RemoteException;
}