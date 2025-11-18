/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package ecoride.ui;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
/**
 *
 * @author sadu
 */
public class invoice extends javax.swing.JFrame {

    // ====== INVOICE DATA STORAGE ======
private ArrayList<InvoiceData> invoiceList = new ArrayList<>();
private static final String INVOICE_FILE = "invoices_data.txt";

// We will read from existing text files:
private static final String BOOKING_FILE  = "bookings_data.txt";
private static final String CAR_FILE      = "cars_data.txt";
private static final String CUSTOMER_FILE = "customers_data.txt";

// Calculation constants – change if your assignment says different
private static final double EXTRA_KM_RATE = 50.0;   // Rs per extra km
private static final double TAX_RATE      = 0.08;   // 8%
private static final double DISCOUNT_RATE = 0.05;   // 5%
private static final double DEPOSIT_FIXED = 5000.0; // fixed deposit

// ================== AUTO-FILL HELPERS ==================
private void fillCarDetailsById() {
   
    String carId = txtCarID.getText().trim();

    if (carId.isEmpty()) {
        txtCarModel.setText("");
        txtCategory.setText("");
        txtDailyRate.setText("");
        return;
    }

    CarData car = findCarById(carId);
    if (car != null) {
        txtCarModel.setText(car.getModel());
        txtCategory.setText(car.getCategory());
        txtDailyRate.setText(String.valueOf(car.getDailyRental()));
    } else {
        txtCarModel.setText("");
        txtCategory.setText("");
        txtDailyRate.setText("");

        JOptionPane.showMessageDialog(this,
                "Car ID " + carId + " not found in Car Management file.",
                "Car Not Found",
                JOptionPane.WARNING_MESSAGE);
    }


}

private void fillCustomerDetailsById() {
   
    String customerId = txtCustomerID.getText().trim();

    if (customerId.isEmpty()) {
        txtCustomerName.setText("");
        return;
    }

    CustomerData cust = findCustomerById(customerId);
    if (cust != null) {
        txtCustomerName.setText(cust.getName());
    } else {
        txtCustomerName.setText("");

        JOptionPane.showMessageDialog(this,
                "Customer ID " + customerId + " not found in Customer Management file.",
                "Customer Not Found",
                JOptionPane.WARNING_MESSAGE);
    }

}
    
    /**
     * Creates new form invoice
     */
    public invoice() {
        setContentPane(new BackgroundPanel("invoice_bg.png"));  // Load invoice background image
        initComponents();
        getContentPane().setBackground(new java.awt.Color(0, 0, 0, 0)); // Transparent panels
        setLocationRelativeTo(null); // Center the frame
        loadInvoicesFromFile();
    refreshInvoiceTable();

    
    
    // deposit is constant
    txtDeposit.setText(String.valueOf(DEPOSIT_FIXED));
}

    private void saveInvoicesToFile() {
    try (BufferedWriter writer = new BufferedWriter(new FileWriter(INVOICE_FILE))) {
        for (InvoiceData inv : invoiceList) {
            writer.write(
                    inv.getInvoiceId() + ";" +
                    inv.getBookingId() + ";" +
                    inv.getCustomerId() + ";" +
                    inv.getCustomerName() + ";" +
                    inv.getCarId() + ";" +
                    inv.getCarModel() + ";" +
                    inv.getCategory() + ";" +
                    inv.getDailyRate() + ";" +
                    inv.getNoOfDays() + ";" +
                    inv.getTotalKm() + ";" +
                    inv.getBasePrice() + ";" +
                    inv.getExtraKmCharge() + ";" +
                    inv.getDiscount() + ";" +
                    inv.getTax() + ";" +
                    inv.getDeposit() + ";" +
                    inv.getFinalAmount()
            );
            writer.newLine();
        }
    } catch (IOException ex) {
        JOptionPane.showMessageDialog(this,
                "Error saving invoices: " + ex.getMessage(),
                "File Error",
                JOptionPane.ERROR_MESSAGE);
    }
}
private void loadInvoicesFromFile() {
    invoiceList.clear();

    try (BufferedReader reader = new BufferedReader(new FileReader(INVOICE_FILE))) {
        String line;
        while ((line = reader.readLine()) != null) {
            String[] p = line.split(";");
            if (p.length == 16) {
                String invoiceId    = p[0];
                String bookingId    = p[1];
                String customerId   = p[2];
                String customerName = p[3];
                String carId        = p[4];
                String carModel     = p[5];
                String category     = p[6];

                double dailyRate    = Double.parseDouble(p[7]);
                int noOfDays        = Integer.parseInt(p[8]);
                double totalKm      = Double.parseDouble(p[9]);
                double basePrice    = Double.parseDouble(p[10]);
                double extraKm      = Double.parseDouble(p[11]);
                double discount     = Double.parseDouble(p[12]);
                double tax          = Double.parseDouble(p[13]);
                double deposit      = Double.parseDouble(p[14]);
                double finalAmount  = Double.parseDouble(p[15]);

                InvoiceData inv = new InvoiceData(invoiceId, bookingId,
                        customerId, customerName,
                        carId, carModel, category,
                        dailyRate, noOfDays, totalKm,
                        basePrice, extraKm, discount,
                        tax, deposit, finalAmount);
                invoiceList.add(inv);
            }
        }
    } catch (IOException ex) {
        System.out.println("No invoice file yet. Starting empty.");
    }
}
private void refreshInvoiceTable() {
    DefaultTableModel model = (DefaultTableModel) tblInvoices.getModel();
    model.setRowCount(0);

    for (InvoiceData inv : invoiceList) {
        model.addRow(new Object[]{
            inv.getInvoiceId(),
            inv.getBookingId(),
            inv.getCustomerName(),
            inv.getCarId(),
            inv.getBasePrice(),
            inv.getDiscount(),
            inv.getTax(),
            inv.getFinalAmount()
        });
    }
}
private void clearInvoiceForm() {
    txtInvoiceID.setText("");
    txtBookingID.setText("");
    txtCustomerID.setText("");
    txtCustomerName.setText("");
    txtCarID.setText("");
    txtCarModel.setText("");
    txtCategory.setText("");
    txtDailyRate.setText("");
    txtDays.setText("");
    txtTotalKM.setText("");
    txtBaseAmount.setText("");
    txtExtraKmCharge.setText("");
    txtDiscount.setText("");
    txtTax.setText("");
    txtDeposit.setText(String.valueOf(DEPOSIT_FIXED));
    txtTotalAmount.setText("");
    tblInvoices.clearSelection();
}
private BookingData findBookingById(String bookingId) {
    try (BufferedReader reader = new BufferedReader(new FileReader(BOOKING_FILE))) {
        String line;
        while ((line = reader.readLine()) != null) {
            String[] p = line.split(";");
            // We expect 8 fields in each booking record:
            // 0: bookingId
            // 1: customerId
            // 2: carId
            // 3: category
            // 4: reservationDate
            // 5: tripStartDate
            // 6: days
            // 7: totalKm
            if (p.length == 8) {
                String bId            = p[0];
                if (bId.equalsIgnoreCase(bookingId)) {
                    String customerId     = p[1];
                    String carId          = p[2];
                    String category       = p[3];
                    String reservationDate= p[4];
                    String tripStartDate  = p[5];
                    int days              = Integer.parseInt(p[6]);
                    int totalKm           = Integer.parseInt(p[7]);

                    // just RETURN the object, no UI here
                    return new BookingData(
                            bId,
                            customerId,
                            carId,
                            category,
                            reservationDate,
                            tripStartDate,
                            days,
                            totalKm
                    );
                }
            }
        }
    } catch (IOException ex) {
        JOptionPane.showMessageDialog(this,
                "Error reading bookings file: " + ex.getMessage(),
                "File Error",
                JOptionPane.ERROR_MESSAGE);
    }
    return null;
}



private CarData findCarById(String carId) {
    try (BufferedReader reader = new BufferedReader(new FileReader(CAR_FILE))) {
        String line;
        while ((line = reader.readLine()) != null) {
            String[] p = line.split(";");
            if (p.length == 5) {
                String cId = p[0];
                if (cId.equalsIgnoreCase(carId)) {
                    String model     = p[1];
                    String category  = p[2];
                    double dailyRate = Double.parseDouble(p[3]);
                    String avail     = p[4];

                    return new CarData(cId, model, category, dailyRate, avail);
                }
            }
        }
    } catch (IOException ex) {
        JOptionPane.showMessageDialog(this,
                "Error reading cars file: " + ex.getMessage(),
                "File Error",
                JOptionPane.ERROR_MESSAGE);
    }
    return null;
}
private CustomerData findCustomerById(String customerId) {
    try (BufferedReader reader = new BufferedReader(new FileReader(CUSTOMER_FILE))) {
        String line;
        while ((line = reader.readLine()) != null) {
            String[] p = line.split(";");
            if (p.length == 5) {
                String cId = p[0];
                if (cId.equalsIgnoreCase(customerId)) {
                    String nic    = p[1];
                    String name   = p[2];
                    String contact= p[3];
                    String email  = p[4];

                    return new CustomerData(cId, nic, name, contact, email);
                }
            }
        }
    } catch (IOException ex) {
        JOptionPane.showMessageDialog(this,
                "Error reading customers file: " + ex.getMessage(),
                "File Error",
                JOptionPane.ERROR_MESSAGE);
    }
    return null;

        
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        lblInvoiceID = new javax.swing.JLabel();
        txtInvoiceID = new javax.swing.JTextField();
        lblBookingID = new javax.swing.JLabel();
        txtBookingID = new javax.swing.JTextField();
        lblCustomerID = new javax.swing.JLabel();
        txtCustomerID = new javax.swing.JTextField();
        lblCustomerName = new javax.swing.JLabel();
        txtCustomerName = new javax.swing.JTextField();
        lblCarID = new javax.swing.JLabel();
        txtCarID = new javax.swing.JTextField();
        lblCarModel = new javax.swing.JLabel();
        txtCarModel = new javax.swing.JTextField();
        lblCategory = new javax.swing.JLabel();
        txtCategory = new javax.swing.JTextField();
        lblDailyRate = new javax.swing.JLabel();
        txtDailyRate = new javax.swing.JTextField();
        lblDays = new javax.swing.JLabel();
        txtDays = new javax.swing.JTextField();
        lblTotalKM = new javax.swing.JLabel();
        txtTotalKM = new javax.swing.JTextField();
        lblBaseAmount = new javax.swing.JLabel();
        txtBaseAmount = new javax.swing.JTextField();
        lblExtraKmCharge = new javax.swing.JLabel();
        txtExtraKmCharge = new javax.swing.JTextField();
        lblDiscount = new javax.swing.JLabel();
        txtDiscount = new javax.swing.JTextField();
        lblTax = new javax.swing.JLabel();
        txtTax = new javax.swing.JTextField();
        lblDeposit = new javax.swing.JLabel();
        txtDeposit = new javax.swing.JTextField();
        lblTotalAmount = new javax.swing.JLabel();
        txtTotalAmount = new javax.swing.JTextField();
        btnCalculate = new javax.swing.JButton();
        btnLoadBooking = new javax.swing.JButton();
        btnSaveInvoice = new javax.swing.JButton();
        btnUpdateInvoice = new javax.swing.JButton();
        btnDeleteInvoice = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        scrollInvoice = new javax.swing.JScrollPane();
        tblInvoices = new javax.swing.JTable();
        btnBacktoMenu = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblTitle.setFont(new java.awt.Font("Helvetica Neue", 1, 24)); // NOI18N
        lblTitle.setText("Invoice Management");

        lblInvoiceID.setFont(new java.awt.Font("Helvetica Neue", 1, 14)); // NOI18N
        lblInvoiceID.setText("Invoice ID");

        lblBookingID.setFont(new java.awt.Font("Helvetica Neue", 1, 14)); // NOI18N
        lblBookingID.setText("Booking ID");

        lblCustomerID.setFont(new java.awt.Font("Helvetica Neue", 1, 14)); // NOI18N
        lblCustomerID.setText("Customer ID");

        lblCustomerName.setFont(new java.awt.Font("Helvetica Neue", 1, 14)); // NOI18N
        lblCustomerName.setText("Customer Name");

        lblCarID.setFont(new java.awt.Font("Helvetica Neue", 1, 14)); // NOI18N
        lblCarID.setText("Car ID");

        lblCarModel.setFont(new java.awt.Font("Helvetica Neue", 1, 14)); // NOI18N
        lblCarModel.setText("Car Model");

        lblCategory.setFont(new java.awt.Font("Helvetica Neue", 1, 14)); // NOI18N
        lblCategory.setText("Category");

        lblDailyRate.setFont(new java.awt.Font("Helvetica Neue", 1, 14)); // NOI18N
        lblDailyRate.setText("Daily Rate");

        lblDays.setFont(new java.awt.Font("Helvetica Neue", 1, 14)); // NOI18N
        lblDays.setText("Days");

        lblTotalKM.setFont(new java.awt.Font("Helvetica Neue", 1, 14)); // NOI18N
        lblTotalKM.setText("Total KM");

        lblBaseAmount.setFont(new java.awt.Font("Helvetica Neue", 1, 14)); // NOI18N
        lblBaseAmount.setText("Base Amount");

        lblExtraKmCharge.setFont(new java.awt.Font("Helvetica Neue", 1, 14)); // NOI18N
        lblExtraKmCharge.setForeground(new java.awt.Color(255, 255, 255));
        lblExtraKmCharge.setText("Extra Km Charge");

        lblDiscount.setFont(new java.awt.Font("Helvetica Neue", 1, 14)); // NOI18N
        lblDiscount.setForeground(new java.awt.Color(255, 255, 255));
        lblDiscount.setText("Discount");

        lblTax.setFont(new java.awt.Font("Helvetica Neue", 1, 14)); // NOI18N
        lblTax.setText("Tax");

        lblDeposit.setFont(new java.awt.Font("Helvetica Neue", 1, 14)); // NOI18N
        lblDeposit.setText("Deposit");

        lblTotalAmount.setFont(new java.awt.Font("Helvetica Neue", 1, 14)); // NOI18N
        lblTotalAmount.setText("Total Amount");

        btnCalculate.setFont(new java.awt.Font("Helvetica Neue", 1, 14)); // NOI18N
        btnCalculate.setText("Calculate");
        btnCalculate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCalculateActionPerformed(evt);
            }
        });

        btnLoadBooking.setFont(new java.awt.Font("Helvetica Neue", 1, 14)); // NOI18N
        btnLoadBooking.setText("Load Booking");
        btnLoadBooking.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLoadBookingActionPerformed(evt);
            }
        });

        btnSaveInvoice.setFont(new java.awt.Font("Helvetica Neue", 1, 14)); // NOI18N
        btnSaveInvoice.setText("Save Invoice");
        btnSaveInvoice.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaveInvoiceActionPerformed(evt);
            }
        });

        btnUpdateInvoice.setFont(new java.awt.Font("Helvetica Neue", 1, 14)); // NOI18N
        btnUpdateInvoice.setText("Update Invoice");
        btnUpdateInvoice.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateInvoiceActionPerformed(evt);
            }
        });

        btnDeleteInvoice.setFont(new java.awt.Font("Helvetica Neue", 1, 14)); // NOI18N
        btnDeleteInvoice.setText("Delete Invoice");
        btnDeleteInvoice.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteInvoiceActionPerformed(evt);
            }
        });

        btnClear.setFont(new java.awt.Font("Helvetica Neue", 1, 14)); // NOI18N
        btnClear.setText("Clear");
        btnClear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClearActionPerformed(evt);
            }
        });

        tblInvoices.setFont(new java.awt.Font("Helvetica Neue", 1, 14)); // NOI18N
        tblInvoices.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Invoice ID", "Booking ID", "Customer Name", "Car ID", "Base Price", "Discount", "Tax", "Total Amount"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        tblInvoices.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblInvoicesMouseClicked(evt);
            }
        });
        scrollInvoice.setViewportView(tblInvoices);

        btnBacktoMenu.setFont(new java.awt.Font("Helvetica Neue", 1, 14)); // NOI18N
        btnBacktoMenu.setText("Back to Menu");
        btnBacktoMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBacktoMenuActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblCustomerName)
                    .addComponent(lblCustomerID)
                    .addComponent(lblBookingID)
                    .addComponent(lblInvoiceID)
                    .addComponent(lblCarID)
                    .addComponent(lblCarModel)
                    .addComponent(lblCategory)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(36, 36, 36)
                        .addComponent(lblDeposit)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(9, 9, 9)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(txtCustomerName, javax.swing.GroupLayout.DEFAULT_SIZE, 120, Short.MAX_VALUE)
                            .addComponent(txtBookingID)
                            .addComponent(txtInvoiceID)
                            .addComponent(txtCustomerID)
                            .addComponent(txtCarID, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtCarModel, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtCategory))
                        .addGap(56, 56, 56)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addComponent(lblExtraKmCharge, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtExtraKmCharge))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblBaseAmount)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txtBaseAmount))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblTotalKM)
                                .addGap(18, 18, 18)
                                .addComponent(txtTotalKM))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblDays)
                                .addGap(18, 18, 18)
                                .addComponent(txtDays))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblDailyRate)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtDailyRate, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblDiscount)
                                    .addComponent(lblTax))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtDiscount)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(0, 0, Short.MAX_VALUE)
                                        .addComponent(txtTax, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(90, 90, 90)
                        .addComponent(lblTotalAmount)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(lblTitle)
                        .addGap(115, 115, 115)
                        .addComponent(btnBacktoMenu)
                        .addGap(9, 9, 9))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(scrollInvoice, javax.swing.GroupLayout.PREFERRED_SIZE, 595, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                    .addGap(30, 30, 30)
                                    .addComponent(txtDeposit, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(57, 57, 57)
                                    .addComponent(txtTotalAmount, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(119, 119, 119)
                                    .addComponent(btnCalculate)))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addComponent(btnLoadBooking)
                                .addGap(27, 27, 27)
                                .addComponent(btnSaveInvoice)
                                .addGap(26, 26, 26)
                                .addComponent(btnUpdateInvoice)
                                .addGap(31, 31, 31)
                                .addComponent(btnDeleteInvoice)
                                .addGap(18, 18, 18)
                                .addComponent(btnClear)))
                        .addGap(0, 32, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(7, 7, 7)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTitle)
                    .addComponent(btnBacktoMenu))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblInvoiceID)
                    .addComponent(txtInvoiceID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtDailyRate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblDailyRate))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblBookingID)
                    .addComponent(txtBookingID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtDays, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblDays))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCustomerID)
                    .addComponent(txtCustomerID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTotalKM)
                    .addComponent(txtTotalKM, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCustomerName)
                    .addComponent(txtCustomerName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblBaseAmount)
                    .addComponent(txtBaseAmount, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCarID)
                    .addComponent(txtCarID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblExtraKmCharge)
                    .addComponent(txtExtraKmCharge, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCarModel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblCarModel)
                    .addComponent(lblDiscount)
                    .addComponent(txtDiscount, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(23, 23, 23)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCategory)
                    .addComponent(txtCategory, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTax)
                    .addComponent(txtTax, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblDeposit)
                    .addComponent(lblTotalAmount))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtDeposit, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTotalAmount, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCalculate))
                .addGap(21, 21, 21)
                .addComponent(scrollInvoice, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnLoadBooking)
                    .addComponent(btnSaveInvoice)
                    .addComponent(btnUpdateInvoice)
                    .addComponent(btnDeleteInvoice)
                    .addComponent(btnClear))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCalculateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCalculateActionPerformed
try {
        double dailyRate = Double.parseDouble(txtDailyRate.getText().trim());
        int days = Integer.parseInt(txtDays.getText().trim());
        double totalKm = Double.parseDouble(txtTotalKM.getText().trim());

        double basePrice = dailyRate * days;

        double allowedKm = days * 100.0;
        double extraKm = 0.0;
        if (totalKm > allowedKm) {
            extraKm = totalKm - allowedKm;
        }

        double extraCharge = extraKm * EXTRA_KM_RATE;
        double discount = basePrice * DISCOUNT_RATE;
        double tax = (basePrice + extraCharge - discount) * TAX_RATE;
        double deposit = DEPOSIT_FIXED;
        double finalAmount = basePrice + extraCharge + tax - discount; // deposit not subtracted

        txtBaseAmount.setText(String.format("%.2f", basePrice));
        txtExtraKmCharge.setText(String.format("%.2f", extraCharge));
        txtDiscount.setText(String.format("%.2f", discount));
        txtTax.setText(String.format("%.2f", tax));
        txtDeposit.setText(String.format("%.2f", deposit));
        txtTotalAmount.setText(String.format("%.2f", finalAmount));

        // ✅ success message
        JOptionPane.showMessageDialog(this,
                "Invoice amount calculated successfully!",
                "Calculated",
                JOptionPane.INFORMATION_MESSAGE);

    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this,
                "Check numeric fields (Daily Rate, Days, Total Km).",
                "Number Format Error",
                JOptionPane.ERROR_MESSAGE);
    }
        // TODO add your handling code here:
    }//GEN-LAST:event_btnCalculateActionPerformed

    private void btnDeleteInvoiceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteInvoiceActionPerformed
int row = tblInvoices.getSelectedRow();
    if (row == -1) {
        JOptionPane.showMessageDialog(this,
                "Select an invoice to delete.",
                "No Selection",
                JOptionPane.WARNING_MESSAGE);
        return;
    }

    int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete this invoice?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION);

    if (confirm == JOptionPane.YES_OPTION) {
        invoiceList.remove(row);
        saveInvoicesToFile();
        refreshInvoiceTable();
        clearInvoiceForm();

        // ✅ success message
        JOptionPane.showMessageDialog(this,
                "Invoice deleted successfully!",
                "Deleted",
                JOptionPane.INFORMATION_MESSAGE);
    }
        // TODO add your handling code here:
    }//GEN-LAST:event_btnDeleteInvoiceActionPerformed

    private void btnLoadBookingActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLoadBookingActionPerformed
String bookingId = txtBookingID.getText().trim();
    if (bookingId.isEmpty()) {
        JOptionPane.showMessageDialog(this,
                "Please enter a Booking ID.",
                "Input Required",
                JOptionPane.WARNING_MESSAGE);
        return;
    }

    BookingData b = findBookingById(bookingId);
    if (b == null) {
        JOptionPane.showMessageDialog(this,
                "Booking " + bookingId + " not found.",
                "Not Found",
                JOptionPane.WARNING_MESSAGE);
        return;
    }

    // Fill booking-related fields
    txtCarID.setText(b.getCarId());
    txtCustomerID.setText(b.getCustomerId());
    txtDays.setText(String.valueOf(b.getDays()));
    txtTotalKM.setText(String.valueOf(b.getTotalKm()));

    // Load car
    CarData car = findCarById(b.getCarId());
    if (car != null) {
        txtCarModel.setText(car.getModel());
        txtCategory.setText(car.getCategory());
        txtDailyRate.setText(String.valueOf(car.getDailyRental()));
    }

    // Load customer
    CustomerData cust = findCustomerById(b.getCustomerId());
    if (cust != null) {
        txtCustomerName.setText(cust.getName());
    }

    // ✅ success message
    JOptionPane.showMessageDialog(this,
            "Booking details loaded successfully!",
            "Loaded",
            JOptionPane.INFORMATION_MESSAGE);
        // TODO add your handling code here:
    }//GEN-LAST:event_btnLoadBookingActionPerformed

    private void btnSaveInvoiceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveInvoiceActionPerformed
String invId = txtInvoiceID.getText().trim();
    String bookingId = txtBookingID.getText().trim();
    String customerId = txtCustomerID.getText().trim();
    String customerName = txtCustomerName.getText().trim();
    String carId = txtCarID.getText().trim();
    String carModel = txtCarModel.getText().trim();
    String category = txtCategory.getText().trim();

    if (invId.isEmpty() || bookingId.isEmpty() || customerId.isEmpty()
            || customerName.isEmpty() || carId.isEmpty()) {
        JOptionPane.showMessageDialog(this,
                "Invoice ID, Booking ID, Customer and Car details are required.",
                "Validation Error",
                JOptionPane.WARNING_MESSAGE);
        return;
    }

    // duplicate invoice id check
    for (InvoiceData existing : invoiceList) {
        if (existing.getInvoiceId().equalsIgnoreCase(invId)) {
            JOptionPane.showMessageDialog(this,
                    "Invoice ID " + invId + " already exists.",
                    "Duplicate Invoice",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
    }

    try {
        double dailyRate   = Double.parseDouble(txtDailyRate.getText().trim());
        int noDays         = Integer.parseInt(txtDays.getText().trim());
        double totalKm     = Double.parseDouble(txtTotalKM.getText().trim());
        double basePrice   = Double.parseDouble(txtBaseAmount.getText().trim());
        double extraCharge = Double.parseDouble(txtExtraKmCharge.getText().trim());
        double discount    = Double.parseDouble(txtDiscount.getText().trim());
        double tax         = Double.parseDouble(txtTax.getText().trim());
        double deposit     = Double.parseDouble(txtDeposit.getText().trim());
        double finalAmount = Double.parseDouble(txtTotalAmount.getText().trim());

        InvoiceData inv = new InvoiceData(invId, bookingId,
                customerId, customerName,
                carId, carModel, category,
                dailyRate, noDays, totalKm,
                basePrice, extraCharge, discount,
                tax, deposit, finalAmount);

        invoiceList.add(inv);
        saveInvoicesToFile();
        refreshInvoiceTable();
        clearInvoiceForm();

        // ✅ success message
        JOptionPane.showMessageDialog(this,
                "Invoice saved successfully!",
                "Success",
                JOptionPane.INFORMATION_MESSAGE);

    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this,
                "Run Calculate before saving, or check numeric fields.",
                "Number Format Error",
                JOptionPane.ERROR_MESSAGE);
    }
        // TODO add your handling code here:
    }//GEN-LAST:event_btnSaveInvoiceActionPerformed

    private void btnUpdateInvoiceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateInvoiceActionPerformed
                                               
    int row = tblInvoices.getSelectedRow();
    if (row == -1) {
        JOptionPane.showMessageDialog(this,
                "Select an invoice to update.",
                "No Selection",
                JOptionPane.WARNING_MESSAGE);
        return;
    }

    String invId = txtInvoiceID.getText().trim();
    String bookingId = txtBookingID.getText().trim();
    String customerId = txtCustomerID.getText().trim();
    String customerName = txtCustomerName.getText().trim();
    String carId = txtCarID.getText().trim();
    String carModel = txtCarModel.getText().trim();
    String category = txtCategory.getText().trim();

    if (invId.isEmpty() || bookingId.isEmpty() || customerId.isEmpty()
            || customerName.isEmpty() || carId.isEmpty()) {
        JOptionPane.showMessageDialog(this,
                "Invoice ID, Booking ID, Customer and Car details are required.",
                "Validation Error",
                JOptionPane.WARNING_MESSAGE);
        return;
    }

    try {
        double dailyRate   = Double.parseDouble(txtDailyRate.getText().trim());
        int noDays         = Integer.parseInt(txtDays.getText().trim());
        double totalKm     = Double.parseDouble(txtTotalKM.getText().trim());
        double basePrice   = Double.parseDouble(txtBaseAmount.getText().trim());
        double extraCharge = Double.parseDouble(txtExtraKmCharge.getText().trim());
        double discount    = Double.parseDouble(txtDiscount.getText().trim());
        double tax         = Double.parseDouble(txtTax.getText().trim());
        double deposit     = Double.parseDouble(txtDeposit.getText().trim());
        double finalAmount = Double.parseDouble(txtTotalAmount.getText().trim());

        InvoiceData inv = invoiceList.get(row);

        inv.setInvoiceId(invId);
        inv.setBookingId(bookingId);
        inv.setCustomerId(customerId);
        inv.setCustomerName(customerName);
        inv.setCarId(carId);
        inv.setCarModel(carModel);
        inv.setCategory(category);
        inv.setDailyRate(dailyRate);
        inv.setNoOfDays(noDays);
        inv.setTotalKm(totalKm);
        inv.setBasePrice(basePrice);
        inv.setExtraKmCharge(extraCharge);
        inv.setDiscount(discount);
        inv.setTax(tax);
        inv.setDeposit(deposit);
        inv.setFinalAmount(finalAmount);

        saveInvoicesToFile();
        refreshInvoiceTable();
        clearInvoiceForm();

        // ✅ success message
        JOptionPane.showMessageDialog(this,
                "Invoice updated successfully!",
                "Success",
                JOptionPane.INFORMATION_MESSAGE);

    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this,
                "Run Calculate before updating, or check numeric fields.",
                "Number Format Error",
                JOptionPane.ERROR_MESSAGE);
    }
        // TODO add your handling code here:
    }//GEN-LAST:event_btnUpdateInvoiceActionPerformed

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
 clearInvoiceForm();
        // TODO add your handling code here:
    }//GEN-LAST:event_btnClearActionPerformed

    private void tblInvoicesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblInvoicesMouseClicked
  int row = tblInvoices.getSelectedRow();
    if (row >= 0) {
        InvoiceData inv = invoiceList.get(row);

        txtInvoiceID.setText(inv.getInvoiceId());
        txtBookingID.setText(inv.getBookingId());
        txtCustomerID.setText(inv.getCustomerId());
        txtCustomerName.setText(inv.getCustomerName());
        txtCarID.setText(inv.getCarId());
        txtCarModel.setText(inv.getCarModel());
        txtCategory.setText(inv.getCategory());
        txtDailyRate.setText(String.valueOf(inv.getDailyRate()));
        txtDays.setText(String.valueOf(inv.getNoOfDays()));
        txtTotalKM.setText(String.valueOf(inv.getTotalKm()));
        txtBaseAmount.setText(String.valueOf(inv.getBasePrice()));
        txtExtraKmCharge.setText(String.valueOf(inv.getExtraKmCharge()));
        txtDiscount.setText(String.valueOf(inv.getDiscount()));
        txtTax.setText(String.valueOf(inv.getTax()));
        txtDeposit.setText(String.valueOf(inv.getDeposit()));
        txtTotalAmount.setText(String.valueOf(inv.getFinalAmount()));
    }

        // TODO add your handling code here:
    }//GEN-LAST:event_tblInvoicesMouseClicked

    private void btnBacktoMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBacktoMenuActionPerformed
new MainDashboard().setVisible(true);  // Open Main Menu
    this.dispose();                   // Close current form
        // TODO add your handling code here:
    }//GEN-LAST:event_btnBacktoMenuActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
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
            java.util.logging.Logger.getLogger(invoice.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(invoice.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(invoice.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(invoice.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new invoice().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBacktoMenu;
    private javax.swing.JButton btnCalculate;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnDeleteInvoice;
    private javax.swing.JButton btnLoadBooking;
    private javax.swing.JButton btnSaveInvoice;
    private javax.swing.JButton btnUpdateInvoice;
    private javax.swing.JLabel lblBaseAmount;
    private javax.swing.JLabel lblBookingID;
    private javax.swing.JLabel lblCarID;
    private javax.swing.JLabel lblCarModel;
    private javax.swing.JLabel lblCategory;
    private javax.swing.JLabel lblCustomerID;
    private javax.swing.JLabel lblCustomerName;
    private javax.swing.JLabel lblDailyRate;
    private javax.swing.JLabel lblDays;
    private javax.swing.JLabel lblDeposit;
    private javax.swing.JLabel lblDiscount;
    private javax.swing.JLabel lblExtraKmCharge;
    private javax.swing.JLabel lblInvoiceID;
    private javax.swing.JLabel lblTax;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblTotalAmount;
    private javax.swing.JLabel lblTotalKM;
    private javax.swing.JScrollPane scrollInvoice;
    private javax.swing.JTable tblInvoices;
    private javax.swing.JTextField txtBaseAmount;
    private javax.swing.JTextField txtBookingID;
    private javax.swing.JTextField txtCarID;
    private javax.swing.JTextField txtCarModel;
    private javax.swing.JTextField txtCategory;
    private javax.swing.JTextField txtCustomerID;
    private javax.swing.JTextField txtCustomerName;
    private javax.swing.JTextField txtDailyRate;
    private javax.swing.JTextField txtDays;
    private javax.swing.JTextField txtDeposit;
    private javax.swing.JTextField txtDiscount;
    private javax.swing.JTextField txtExtraKmCharge;
    private javax.swing.JTextField txtInvoiceID;
    private javax.swing.JTextField txtTax;
    private javax.swing.JTextField txtTotalAmount;
    private javax.swing.JTextField txtTotalKM;
    // End of variables declaration//GEN-END:variables
}
