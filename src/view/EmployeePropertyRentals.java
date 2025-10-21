/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package view;


import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;


import java.util.List;


import javax.swing.JOptionPane;


import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;

import model.PropertyRentals;
import service.PropertyRentalsService;
import service.PropertyService;
import java.text.MessageFormat;
import javax.print.attribute.HashPrintRequestAttributeSet;
import javax.print.attribute.PrintRequestAttributeSet;
import javax.print.attribute.standard.OrientationRequested;
import javax.swing.JTable;
import model.Tenant;
import service.TenantService;

/**
 *
 * @author Birori Sonia
 */

public class EmployeePropertyRentals extends javax.swing.JFrame {
    

    
    DefaultTableModel mod = new DefaultTableModel();
        DefaultTableModel prentalsmod = new DefaultTableModel();
    String type;
    
      private String user_name;
    public EmployeePropertyRentals(String username) {
        initComponents();
           this.user_name = username;
        usndisp.setText(username);
    
        addrentalTableColumns();
         addTableColumns();
        addTableRows();
        clearAllFields();

addrentalTableRows();
   
   
             
        properttype.setEditable(false);
pricepermonth.setEditable(false);
tenantcombobox();
      maxid(); 
    }
    
    
    
    private void tenantcombobox(){  
    tenantname.removeAllItems();
    try{
        Registry registry = LocateRegistry.getRegistry("127.0.0.1",6000);
        TenantService service = (TenantService)registry.lookup("tenantcall");
        List<Tenant> cust = service.retrieveTenants();
        for(Tenant thec : cust){
          tenantname.addItem(thec);
        
        }
       
    }catch(Exception ex){
        ex.printStackTrace();
    }
    }
    
    
    
    
    
 public void maxid(){ 
    try {
    // Connect to the RMI server
    Registry registry = LocateRegistry.getRegistry("127.0.0.1", 6000);
    PropertyRentalsService propertyreService = (PropertyRentalsService) registry.lookup("propertyrentalscall");

    // Fetch the maximum property ID via the server
    int maxId = propertyreService.getMaxId();

    // Set the maxId to the text field
    idtxt.setText(String.valueOf(maxId));
} catch (Exception ex) {
    ex.printStackTrace();
    JOptionPane.showMessageDialog(null, "An error occurred while fetching the maximum property rentals ID", "Error", JOptionPane.ERROR_MESSAGE);
}
    }


         public void addrentalTableColumns(){
        proprentaltable.setModel(prentalsmod);
         prentalsmod.addColumn("id");
        prentalsmod.addColumn("tenant_name");
        prentalsmod.addColumn("property_type");
        prentalsmod.addColumn("price_per_month"); 
           
        prentalsmod.addColumn("renting_data");
         prentalsmod.addColumn("renting_period");
          prentalsmod.addColumn("total_payment");
    }
     public void addTableColumns(){
        proptable.setModel(mod);
         mod.addColumn("id");
        mod.addColumn("location");
        mod.addColumn("rental_price");
        mod.addColumn("status"); 
           
        mod.addColumn("property_type");
        
    }
public void addTableRows() {
    try {
        // Connect to the RMI server
        Registry registry = LocateRegistry.getRegistry("127.0.0.1", 6000);
        PropertyService propertyService = (PropertyService) registry.lookup("propertycall");

        // Retrieve available properties from the server
        List<model.Property> availableProperties = propertyService.retrieveAvailableProperties();
        mod.setRowCount(0); // Clear the existing rows in the table

        // Populate the table with the available properties
        for (model.Property property : availableProperties) {
            mod.addRow(new Object[] {
                property.getProperty_id(),
                property.getLocation(),
                property.getRental_price(),
                property.getStatus(),
                property.getProperty_type(),
            });
        }
    } catch (Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(null, "Error fetching available properties from the server", "Error", JOptionPane.ERROR_MESSAGE);
    }
}
     
public void addrentalTableRows() {
    try {
        // Connect to the RMI server
        Registry registry = LocateRegistry.getRegistry("127.0.0.1", 6000);
        PropertyRentalsService propertyRentalsService = (PropertyRentalsService) registry.lookup("propertyrentalscall");

        // Retrieve property rentals from the server
        List<model.PropertyRentals> propertyRentals = propertyRentalsService.retrievePropertyRentals();
        prentalsmod.setRowCount(0); // Clear existing rows in the table

        // Populate the table with retrieved property rental data
        for (model.PropertyRentals rental : propertyRentals) {
            prentalsmod.addRow(new Object[] {
                rental.getProperty_rentals_id(),
                rental.getTenant(),
                rental.getProperty_type(),
                rental.getPrice_per_month(),
                rental.getRenting_date(),
                rental.getRenting_period(),
                rental.getTotal_payment(),
            });
        }
    } catch (Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(null, "Error fetching property rental data from the server", "Error", JOptionPane.ERROR_MESSAGE);
    }
}

       public void clearAllFields(){
       maxid(); 
    tenantname.setSelectedIndex(-1);
        properttype.setText("");
        pricepermonth.setText("");
      rentperiodtxt.setText("");
    
        rentaldatetxt.setDate(null);
    
    }
       
       
       
    
    
    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jComboBox1 = new javax.swing.JComboBox<>();
        jPanel7 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        categorycurrency3 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        proptable = new javax.swing.JTable();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        idtxt = new javax.swing.JLabel();
        clear = new javax.swing.JButton();
        categorycurrency4 = new javax.swing.JLabel();
        properttype = new javax.swing.JTextField();
        addproprent = new javax.swing.JButton();
        jLabel25 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        proprentaltable = new javax.swing.JTable();
        jLabel26 = new javax.swing.JLabel();
        tenantname = new javax.swing.JComboBox<>();
        rentaldatetxt = new com.toedter.calendar.JDateChooser();
        jLabel28 = new javax.swing.JLabel();
        rentperiodtxt = new javax.swing.JTextField();
        jLabel16 = new javax.swing.JLabel();
        pricepermonth = new javax.swing.JTextField();
        Prinbtn = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        X = new javax.swing.JLabel();
        logout = new javax.swing.JLabel();
        dashboardlink = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        proplink = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        tenlink = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        proprentlink = new javax.swing.JLabel();
        proprnetlink = new javax.swing.JLabel();
        dashboard3 = new javax.swing.JLabel();
        usndisp = new javax.swing.JLabel();

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentShown(java.awt.event.ComponentEvent evt) {
                formComponentShown(evt);
            }
        });

        jPanel7.setBackground(new java.awt.Color(0, 153, 153));

        jPanel8.setBackground(new java.awt.Color(204, 204, 204));

        categorycurrency3.setFont(new java.awt.Font("Elephant", 0, 18)); // NOI18N
        categorycurrency3.setForeground(new java.awt.Color(0, 153, 153));
        categorycurrency3.setText("Renting Date");

        proptable.setBackground(new java.awt.Color(0, 153, 153));
        proptable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "property_id", "location", "rental_price", "status", "property_type"
            }
        ));
        proptable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                proptableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(proptable);

        jLabel17.setFont(new java.awt.Font("Elephant", 0, 14)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(0, 153, 153));
        jLabel17.setText("PROPERTY LIST");

        jLabel18.setFont(new java.awt.Font("Elephant", 0, 18)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(0, 153, 153));
        jLabel18.setText("PROPERTY RENTAL MANAGEMENT");

        idtxt.setFont(new java.awt.Font("Elephant", 0, 18)); // NOI18N
        idtxt.setForeground(new java.awt.Color(204, 204, 204));
        idtxt.setText("idtxt");

        clear.setBackground(new java.awt.Color(0, 153, 153));
        clear.setFont(new java.awt.Font("Elephant", 0, 14)); // NOI18N
        clear.setForeground(new java.awt.Color(255, 255, 255));
        clear.setText("Clear");
        clear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearActionPerformed(evt);
            }
        });

        categorycurrency4.setFont(new java.awt.Font("Elephant", 0, 18)); // NOI18N
        categorycurrency4.setForeground(new java.awt.Color(0, 153, 153));
        categorycurrency4.setText("Tenant Name");

        addproprent.setBackground(new java.awt.Color(0, 153, 153));
        addproprent.setFont(new java.awt.Font("Elephant", 0, 14)); // NOI18N
        addproprent.setForeground(new java.awt.Color(255, 255, 255));
        addproprent.setText("Add ");
        addproprent.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addproprentActionPerformed(evt);
            }
        });

        jLabel25.setFont(new java.awt.Font("Elephant", 0, 18)); // NOI18N
        jLabel25.setForeground(new java.awt.Color(0, 153, 153));
        jLabel25.setText("Property Type");

        proprentaltable.setBackground(new java.awt.Color(0, 153, 153));
        proprentaltable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "id", "tenant_name", "property_type", "pricepermonth", "rentingdate", "rentingperiod", "totalpayment"
            }
        ));
        proprentaltable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                proprentaltableMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(proprentaltable);

        jLabel26.setFont(new java.awt.Font("Elephant", 0, 14)); // NOI18N
        jLabel26.setForeground(new java.awt.Color(0, 153, 153));
        jLabel26.setText("PROPERTY RENTALS LIST");

        jLabel28.setFont(new java.awt.Font("Elephant", 0, 18)); // NOI18N
        jLabel28.setForeground(new java.awt.Color(0, 153, 153));
        jLabel28.setText("Renting Period ");

        jLabel16.setFont(new java.awt.Font("Elephant", 0, 18)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(0, 153, 153));
        jLabel16.setText("Price Per month");

        Prinbtn.setBackground(new java.awt.Color(0, 153, 153));
        Prinbtn.setFont(new java.awt.Font("Elephant", 0, 14)); // NOI18N
        Prinbtn.setForeground(new java.awt.Color(255, 255, 255));
        Prinbtn.setText("Print");
        Prinbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PrinbtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(Prinbtn, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(243, 243, 243))
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel8Layout.createSequentialGroup()
                                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(tenantname, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel25)
                                    .addComponent(properttype, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(categorycurrency3)
                                    .addComponent(rentaldatetxt, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel28)
                                    .addComponent(rentperiodtxt)
                                    .addComponent(jLabel16)
                                    .addComponent(pricepermonth)
                                    .addGroup(jPanel8Layout.createSequentialGroup()
                                        .addGap(15, 15, 15)
                                        .addComponent(categorycurrency4)))
                                .addGap(65, 65, 65))
                            .addGroup(jPanel8Layout.createSequentialGroup()
                                .addComponent(addproprent, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(clear, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(8, 8, 8)))
                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel8Layout.createSequentialGroup()
                                .addGap(175, 175, 175)
                                .addComponent(jLabel17)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 533, Short.MAX_VALUE)
                                .addGap(35, 35, 35))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel26)
                                .addGap(153, 153, 153))
                            .addGroup(jPanel8Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 562, Short.MAX_VALUE)
                                .addContainerGap())))
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addComponent(idtxt, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(159, 159, 159)
                        .addComponent(jLabel18)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel18)
                    .addComponent(idtxt))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel17)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel26)
                        .addGap(6, 6, 6))
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addComponent(categorycurrency4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tenantname, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel25)
                        .addGap(18, 18, 18)
                        .addComponent(properttype, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(26, 26, 26)
                        .addComponent(categorycurrency3)
                        .addGap(18, 18, 18)
                        .addComponent(rentaldatetxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addGap(1, 1, 1)
                        .addComponent(jLabel16)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(pricepermonth, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel28)
                        .addGap(18, 18, 18)
                        .addComponent(rentperiodtxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(54, 54, 54)
                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(addproprent)
                            .addComponent(clear))
                        .addGap(121, 121, 121))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createSequentialGroup()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 276, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(Prinbtn)
                        .addGap(12, 12, 12))))
        );

        jLabel1.setFont(new java.awt.Font("Elephant", 1, 18)); // NOI18N
        jLabel1.setText(" RENT MANAGEMENT SYSTEM");

        X.setFont(new java.awt.Font("Dialog", 1, 24)); // NOI18N
        X.setText("X");
        X.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                XMouseClicked(evt);
            }
        });

        logout.setFont(new java.awt.Font("Elephant", 1, 21)); // NOI18N
        logout.setText("Logout");
        logout.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                logoutMouseClicked(evt);
            }
        });

        dashboardlink.setFont(new java.awt.Font("Elephant", 1, 21)); // NOI18N
        dashboardlink.setText("Dashboard");
        dashboardlink.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                dashboardlinkMouseClicked(evt);
            }
        });

        jLabel22.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/power-off.png"))); // NOI18N

        jLabel24.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/d.png"))); // NOI18N

        jLabel27.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/propertyimage.png"))); // NOI18N

        proplink.setFont(new java.awt.Font("Elephant", 1, 21)); // NOI18N
        proplink.setText("Property");
        proplink.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                proplinkMouseClicked(evt);
            }
        });

        jLabel19.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/tenantimage.png"))); // NOI18N

        tenlink.setFont(new java.awt.Font("Elephant", 1, 21)); // NOI18N
        tenlink.setText("Tenant");
        tenlink.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tenlinkMouseClicked(evt);
            }
        });

        jLabel20.setIcon(new javax.swing.ImageIcon(getClass().getResource("/view/money-bag.png"))); // NOI18N

        proprentlink.setFont(new java.awt.Font("Elephant", 1, 21)); // NOI18N
        proprentlink.setText("Property");
        proprentlink.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                proprentlinkMouseClicked(evt);
            }
        });

        proprnetlink.setFont(new java.awt.Font("Elephant", 1, 21)); // NOI18N
        proprnetlink.setText("Rentals");
        proprnetlink.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                proprnetlinkMouseClicked(evt);
            }
        });

        dashboard3.setFont(new java.awt.Font("Segoe Print", 1, 24)); // NOI18N
        dashboard3.setForeground(new java.awt.Color(0, 0, 0));
        dashboard3.setText("Welcome,");
        dashboard3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                dashboard3MouseClicked(evt);
            }
        });

        usndisp.setFont(new java.awt.Font("Segoe Print", 1, 21)); // NOI18N
        usndisp.setForeground(new java.awt.Color(0, 0, 0));
        usndisp.setText("Username");
        usndisp.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                usndispMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addComponent(jLabel22)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(logout))
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel7Layout.createSequentialGroup()
                                .addComponent(jLabel24, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(dashboardlink))
                            .addGroup(jPanel7Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel7Layout.createSequentialGroup()
                                        .addComponent(jLabel19)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(tenlink))
                                    .addGroup(jPanel7Layout.createSequentialGroup()
                                        .addComponent(jLabel27, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(proplink))))
                            .addGroup(jPanel7Layout.createSequentialGroup()
                                .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(proprentlink)
                                    .addComponent(proprnetlink)))))
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(dashboard3)
                            .addComponent(usndisp))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 529, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(40, 40, 40)
                        .addComponent(X)
                        .addGap(22, 22, 22))))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(X)
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addComponent(dashboard3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(usndisp, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(dashboardlink, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel24))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel27, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(proplink))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel19, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(tenlink, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel20, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(proprentlink)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(proprnetlink, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 379, Short.MAX_VALUE)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel22, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(logout, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel7, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void proptableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_proptableMouseClicked
        // TODO add your handling code here:
        int i = proptable.getSelectedRow();
        TableModel model = proptable.getModel();
    pricepermonth.setText(model.getValueAt(i,2).toString());
        properttype.setText(model.getValueAt(i,4).toString());
        
  
    }//GEN-LAST:event_proptableMouseClicked
    
    
    private void addproprentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addproprentActionPerformed
        // TODO add your handling code here:
try {
    // Connect to the RMI server
    Registry registry = LocateRegistry.getRegistry("127.0.0.1", 6000);
    PropertyRentalsService propertyRentalsService = (PropertyRentalsService) registry.lookup("propertyrentalscall");
    PropertyService propertyService = (PropertyService) registry.lookup("propertycall");

    if (properttype.getText().trim().isEmpty()
            || pricepermonth.getText().trim().isEmpty()
            || rentaldatetxt.getDate() == null
            || rentperiodtxt.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(null, "All Fields are required", "Message", JOptionPane.ERROR_MESSAGE);
    } else {
        // Calculate Total Payment
        int pricePerMonth = Integer.parseInt(pricepermonth.getText());
        int rentingPeriod = Integer.parseInt(rentperiodtxt.getText());
        int totalPayment = pricePerMonth * rentingPeriod;

        // Get Property Details
        int selectedRow = proptable.getSelectedRow();
        TableModel model = proptable.getModel();

        int propertyId = Integer.parseInt(model.getValueAt(selectedRow, 0).toString());
        Tenant tenantName = (Tenant) tenantname.getSelectedItem();
        String propertyType = properttype.getText().trim();

        // Set up PropertyRentals object
        PropertyRentals propertyRentals = new PropertyRentals();
        int propertyRentalsId = propertyRentalsService.getMaxId(); // Fetch max ID from the server
        propertyRentals.setProperty_rentals_id(propertyRentalsId);
        propertyRentals.setTenant(tenantName);       
        
        propertyRentals.setProperty_type(propertyType);
        propertyRentals.setPrice_per_month(pricePerMonth);
        propertyRentals.setRenting_date(new java.sql.Date(rentaldatetxt.getDate().getTime())); // Convert Date to SQL Date
        propertyRentals.setRenting_period(rentingPeriod);
        propertyRentals.setTotal_payment(totalPayment);

        // Save Property Rentals via server
        PropertyRentals registeredRental = propertyRentalsService.registerPropertyRental(propertyRentals);
        if (registeredRental != null) {
            JOptionPane.showMessageDialog(null, "Property Rental Added Successfully");

            // Update the house status to "Rented"
            boolean statusUpdated = propertyService.updatePropertyStatus(propertyId, "Rented");

            if (statusUpdated) {
                // Determine dynamic message based on property type
                String message = propertyType.equalsIgnoreCase("House") ? "House status updated to 'Rented'" :
                        propertyType.equalsIgnoreCase("Apartment") ? "Apartment status updated to 'Rented'" :
                                "Property status updated to 'Rented'";
                JOptionPane.showMessageDialog(null, message);
            } else {
                JOptionPane.showMessageDialog(null, "Failed to update house status", "Error", JOptionPane.ERROR_MESSAGE);
            }

            addTableRows(); // Refresh property table
            addrentalTableRows(); // Refresh rental table
            clearAllFields(); // Clear form fields after successful operation
        }
    }
} catch (NumberFormatException nfe) {
    JOptionPane.showMessageDialog(null, "Invalid number format. Please check your inputs.", "Error", JOptionPane.ERROR_MESSAGE);
} catch (Exception ex) {
    ex.printStackTrace();
    JOptionPane.showMessageDialog(null, "An error occurred while connecting to the server", "Error", JOptionPane.ERROR_MESSAGE);
}
    }//GEN-LAST:event_addproprentActionPerformed

    private void clearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearActionPerformed
        // TODO add your handling code here:
        clearAllFields();
     
    }//GEN-LAST:event_clearActionPerformed

    private void XMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_XMouseClicked
        // TODO add your handling code here:
        int b = JOptionPane.showConfirmDialog(null,"Do you really want to Logout","Select",JOptionPane.YES_NO_OPTION);
        if (b==0) {
         login a = new login();
         a.show();
         dispose();
        }
    }//GEN-LAST:event_XMouseClicked

    private void logoutMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logoutMouseClicked
        // TODO add your handling code here:
         int b = JOptionPane.showConfirmDialog(null,"Do you really want to Logout","Select",JOptionPane.YES_NO_OPTION);
        if (b==0) {
            login a = new login();
         a.show();
         dispose();
        }
    }//GEN-LAST:event_logoutMouseClicked

    private void dashboardlinkMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dashboardlinkMouseClicked
        // TODO add your handling code here:
        
        Employeedashboard c = new Employeedashboard(user_name);
        c.show();
        dispose();
    }//GEN-LAST:event_dashboardlinkMouseClicked

    private void proprentaltableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_proprentaltableMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_proprentaltableMouseClicked

    private void formComponentShown(java.awt.event.ComponentEvent evt) {//GEN-FIRST:event_formComponentShown
        // TODO add your handling code here:
        

        
        
    }//GEN-LAST:event_formComponentShown

    private void proplinkMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_proplinkMouseClicked
        // TODO add your handling code here:
      
        EmployeeProperty c = new EmployeeProperty(user_name);
        c.show();
        dispose();
    }//GEN-LAST:event_proplinkMouseClicked

    private void tenlinkMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tenlinkMouseClicked
        // TODO add your handling code here:
        EmployeeTenant c = new EmployeeTenant(user_name);
        c.show();
        dispose();
    }//GEN-LAST:event_tenlinkMouseClicked

    private void proprentlinkMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_proprentlinkMouseClicked
        // TODO add your handling code here:

EmployeePropertyRentals a = new EmployeePropertyRentals(user_name);
a.show();
dispose();
    }//GEN-LAST:event_proprentlinkMouseClicked

    private void proprnetlinkMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_proprnetlinkMouseClicked
        // TODO add your handling code here:
 
EmployeePropertyRentals a = new EmployeePropertyRentals(user_name);
a.show();
dispose();
    }//GEN-LAST:event_proprnetlinkMouseClicked

    private void dashboard3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dashboard3MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_dashboard3MouseClicked

    private void usndispMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_usndispMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_usndispMouseClicked

    private void PrinbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PrinbtnActionPerformed
        // TODO add your handling code here:
        
                                          MessageFormat header = new MessageFormat(" Property Rentals List");
        try {
            PrintRequestAttributeSet set = new HashPrintRequestAttributeSet();
            set.add(OrientationRequested.PORTRAIT);
            proprentaltable.print(JTable.PrintMode.FIT_WIDTH, header, header, true, set, true);
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        
        
        
        
        
    }//GEN-LAST:event_PrinbtnActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
          String username = "your username";
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(EmployeePropertyRentals.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(EmployeePropertyRentals.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(EmployeePropertyRentals.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(EmployeePropertyRentals.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new EmployeePropertyRentals(username).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Prinbtn;
    private javax.swing.JLabel X;
    private javax.swing.JButton addproprent;
    private javax.swing.JLabel categorycurrency3;
    private javax.swing.JLabel categorycurrency4;
    private javax.swing.JButton clear;
    private javax.swing.JLabel dashboard3;
    private javax.swing.JLabel dashboardlink;
    private javax.swing.JLabel idtxt;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel logout;
    private javax.swing.JTextField pricepermonth;
    private javax.swing.JTextField properttype;
    private javax.swing.JLabel proplink;
    private javax.swing.JTable proprentaltable;
    private javax.swing.JLabel proprentlink;
    private javax.swing.JLabel proprnetlink;
    private javax.swing.JTable proptable;
    private com.toedter.calendar.JDateChooser rentaldatetxt;
    private javax.swing.JTextField rentperiodtxt;
    private javax.swing.JComboBox<Tenant> tenantname;
    private javax.swing.JLabel tenlink;
    private javax.swing.JLabel usndisp;
    // End of variables declaration//GEN-END:variables
}
