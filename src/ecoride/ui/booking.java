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

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
/**
 *
 * @author sadu
 */
public class booking extends javax.swing.JFrame {
private ArrayList<BookingData> bookingList = new ArrayList<>();
    private static final String BOOKING_FILE = "bookings_data.txt";
    private DateTimeFormatter dateFmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    /**
     * Creates new form booking
     */
    public booking() {
        setContentPane(new BackgroundPanel("booking_bg.png"));  // Load booking background image
        initComponents();
        getContentPane().setBackground(new java.awt.Color(0, 0, 0, 0)); // Transparent panels
        setLocationRelativeTo(null); // Center the frame
        loadBookingsFromFile();
        refreshBookingTable();
    }

        private void clearBookingForm() {
        txtBookingID.setText("");
        txtCustomerID.setText("");
        txtCarID.setText("");
        cmbCategory.setSelectedIndex(0);
        txtReservationDate.setText("");
        txtStartDate.setText("");
        txtDays.setText("");
        txtTotalKM.setText("");
        tblBookings.clearSelection();
    }
    private void saveBookingsToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(BOOKING_FILE))) {
            for (BookingData b : bookingList) {
                writer.write(
                    b.getBookingId() + ";" +
                    b.getCustomerId() + ";" +
                    b.getCarId() + ";" +
                    b.getCategory() + ";" +
                    b.getReservationDate() + ";" +
                    b.getTripStartDate() + ";" +
                    b.getDays() + ";" +
                    b.getTotalKm()
                );
                writer.newLine();
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this,
                    "Error saving bookings: " + ex.getMessage(),
                    "File Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
    private void loadBookingsFromFile() {
        bookingList.clear();

        try (BufferedReader reader = new BufferedReader(new FileReader(BOOKING_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] p = line.split(";");
                if (p.length == 8) {
                    String bookingId   = p[0];
                    String customerId  = p[1];
                    String carId       = p[2];
                    String category    = p[3];
                    String reservation = p[4];
                    String tripStart   = p[5];
                    int days           = Integer.parseInt(p[6]);
                    int totalKm        = Integer.parseInt(p[7]);

                    BookingData b = new BookingData(
                            bookingId, customerId, carId,
                            category, reservation, tripStart,
                            days, totalKm
                    );
                    bookingList.add(b);
                }
            }
        } catch (IOException ex) {
            System.out.println("No saved booking file found.");
        }
    }
    private void refreshBookingTable() {
        DefaultTableModel model = (DefaultTableModel) tblBookings.getModel();
        model.setRowCount(0);

        for (BookingData b : bookingList) {
            model.addRow(new Object[]{
                b.getBookingId(),
                b.getCustomerId(),
                b.getCarId(),
                b.getCategory(),
                b.getReservationDate(),
                b.getTripStartDate(),
                b.getDays(),
                b.getTotalKm()
            });
        }
    }
    private BookingData createBookingWithValidation(
            String bookingId, String customerId, String carId,
            String category, String reservationDateStr,
            String tripStartDateStr, int days, int totalKm) {

        // Parse and validate dates
        LocalDate reservationDate;
        LocalDate tripStartDate;
        try {
            reservationDate = LocalDate.parse(reservationDateStr, dateFmt);
            tripStartDate   = LocalDate.parse(tripStartDateStr, dateFmt);
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this,
                    "Dates must be in format yyyy-MM-dd (e.g. 2025-11-20).",
                    "Invalid Date Format",
                    JOptionPane.ERROR_MESSAGE);
            return null;
        }

        if (tripStartDate.isBefore(reservationDate)) {
            JOptionPane.showMessageDialog(this,
                    "Trip Start Date cannot be before Reservation Date.",
                    "Date Error",
                    JOptionPane.WARNING_MESSAGE);
            return null;
        }

        long daysBetween = ChronoUnit.DAYS.between(reservationDate, tripStartDate);
        if (daysBetween < 3) {
            JOptionPane.showMessageDialog(this,
                    "Car must be reserved at least 3 days before the trip.\n",
                    
                    "Reservation Too Late",
                    JOptionPane.WARNING_MESSAGE);
            return null;
        }

        // If all good, create BookingData (no price calculations)
        return new BookingData(
                bookingId, customerId, carId,
                category, reservationDateStr, tripStartDateStr,
                days, totalKm
        );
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
        lblBookingID = new javax.swing.JLabel();
        txtBookingID = new javax.swing.JTextField();
        lblCustomerID = new javax.swing.JLabel();
        txtCustomerID = new javax.swing.JTextField();
        lblCarID = new javax.swing.JLabel();
        txtCarID = new javax.swing.JTextField();
        lblCategory = new javax.swing.JLabel();
        cmbCategory = new javax.swing.JComboBox<>();
        lblReservationDate = new javax.swing.JLabel();
        txtReservationDate = new javax.swing.JTextField();
        lblStartDate = new javax.swing.JLabel();
        txtStartDate = new javax.swing.JTextField();
        lblDays = new javax.swing.JLabel();
        txtDays = new javax.swing.JTextField();
        lblTotalKM = new javax.swing.JLabel();
        txtTotalKM = new javax.swing.JTextField();
        btnAddBooking = new javax.swing.JButton();
        btnUpdateBooking = new javax.swing.JButton();
        btnDeleteBooking = new javax.swing.JButton();
        btnClearBooking = new javax.swing.JButton();
        scrollBookings = new javax.swing.JScrollPane();
        tblBookings = new javax.swing.JTable();
        btnBacktoMenu = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblTitle.setFont(new java.awt.Font("Helvetica Neue", 1, 24)); // NOI18N
        lblTitle.setText("Booking Management");

        lblBookingID.setFont(new java.awt.Font("Helvetica Neue", 1, 14)); // NOI18N
        lblBookingID.setText("Booking ID");

        lblCustomerID.setFont(new java.awt.Font("Helvetica Neue", 1, 14)); // NOI18N
        lblCustomerID.setText("Customer ID");

        lblCarID.setFont(new java.awt.Font("Helvetica Neue", 1, 14)); // NOI18N
        lblCarID.setText("Car ID");

        lblCategory.setFont(new java.awt.Font("Helvetica Neue", 1, 14)); // NOI18N
        lblCategory.setText("Category");

        cmbCategory.setFont(new java.awt.Font("Helvetica Neue", 0, 14)); // NOI18N
        cmbCategory.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Compact Petrol", "Hybrid", "Electric", "Luxury SUV" }));

        lblReservationDate.setFont(new java.awt.Font("Helvetica Neue", 1, 14)); // NOI18N
        lblReservationDate.setText("Reservation Date");

        lblStartDate.setFont(new java.awt.Font("Helvetica Neue", 1, 14)); // NOI18N
        lblStartDate.setText("Start Date");

        lblDays.setFont(new java.awt.Font("Helvetica Neue", 1, 14)); // NOI18N
        lblDays.setText("Days");

        lblTotalKM.setFont(new java.awt.Font("Helvetica Neue", 1, 14)); // NOI18N
        lblTotalKM.setText("Total KM");

        btnAddBooking.setFont(new java.awt.Font("Helvetica Neue", 1, 14)); // NOI18N
        btnAddBooking.setText("Add Booking");
        btnAddBooking.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddBookingActionPerformed(evt);
            }
        });

        btnUpdateBooking.setFont(new java.awt.Font("Helvetica Neue", 1, 14)); // NOI18N
        btnUpdateBooking.setText("Update Booking");
        btnUpdateBooking.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateBookingActionPerformed(evt);
            }
        });

        btnDeleteBooking.setFont(new java.awt.Font("Helvetica Neue", 1, 14)); // NOI18N
        btnDeleteBooking.setText("Delete Booking");
        btnDeleteBooking.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteBookingActionPerformed(evt);
            }
        });

        btnClearBooking.setFont(new java.awt.Font("Helvetica Neue", 1, 14)); // NOI18N
        btnClearBooking.setText("Clear Booking");
        btnClearBooking.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClearBookingActionPerformed(evt);
            }
        });

        tblBookings.setFont(new java.awt.Font("Helvetica Neue", 1, 14)); // NOI18N
        tblBookings.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Booking ID", "Customer ID", "Car ID", "Category", "Reservation date", "Start Date", "Days", "Total KM"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        tblBookings.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblBookingsMouseClicked(evt);
            }
        });
        scrollBookings.setViewportView(tblBookings);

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
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(41, 41, 41)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblReservationDate)
                            .addComponent(lblCustomerID)
                            .addComponent(lblBookingID)
                            .addComponent(lblCarID)
                            .addComponent(lblCategory)
                            .addComponent(lblStartDate)
                            .addComponent(lblDays)
                            .addComponent(lblTotalKM)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(btnBacktoMenu)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(67, 67, 67)
                        .addComponent(lblTitle))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(txtTotalKM, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 109, Short.MAX_VALUE)
                                    .addComponent(txtDays, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtStartDate, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtReservationDate, javax.swing.GroupLayout.Alignment.LEADING))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(btnDeleteBooking, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(btnAddBooking, javax.swing.GroupLayout.Alignment.TRAILING))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(btnClearBooking, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(btnUpdateBooking, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(cmbCategory, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addComponent(txtCarID, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 111, Short.MAX_VALUE)
                                        .addComponent(txtCustomerID, javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(txtBookingID, javax.swing.GroupLayout.Alignment.LEADING)))
                                .addGap(0, 0, Short.MAX_VALUE)))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(scrollBookings)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTitle)
                    .addComponent(btnBacktoMenu))
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblBookingID)
                    .addComponent(txtBookingID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(29, 29, 29)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCustomerID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblCustomerID))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCarID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblCarID))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCategory)
                    .addComponent(cmbCategory, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblReservationDate)
                    .addComponent(txtReservationDate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnUpdateBooking)
                    .addComponent(btnAddBooking))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblStartDate)
                    .addComponent(txtStartDate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblDays)
                            .addComponent(txtDays, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblTotalKM)
                            .addComponent(txtTotalKM, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 50, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnDeleteBooking)
                            .addComponent(btnClearBooking))
                        .addGap(31, 31, 31)))
                .addComponent(scrollBookings, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAddBookingActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddBookingActionPerformed
  String bookingId = txtBookingID.getText().trim();
    String customerId = txtCustomerID.getText().trim();
    String carId = txtCarID.getText().trim();
    String category = (String) cmbCategory.getSelectedItem();
    String reservationDateStr = txtReservationDate.getText().trim();
    String tripStartDateStr   = txtStartDate.getText().trim();
    String daysStr = txtDays.getText().trim();
    String totalKmStr = txtTotalKM.getText().trim();

    if (bookingId.isEmpty() || customerId.isEmpty() || carId.isEmpty() ||
        category == null || reservationDateStr.isEmpty() ||
        tripStartDateStr.isEmpty() || daysStr.isEmpty() || totalKmStr.isEmpty()) {

        JOptionPane.showMessageDialog(this,
                "All fields must be filled.",
                "Validation Error",
                JOptionPane.WARNING_MESSAGE);
        return;
    }

    int days;
    int totalKm;
    try {
        days = Integer.parseInt(daysStr);
        totalKm = Integer.parseInt(totalKmStr);
    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this,
                "Days and Total Km must be numeric.",
                "Validation Error",
                JOptionPane.WARNING_MESSAGE);
        return;
    }

    // Booking ID duplicate check
    for (BookingData existing : bookingList) {
        if (existing.getBookingId().equalsIgnoreCase(bookingId)) {
            JOptionPane.showMessageDialog(this,
                    "Booking ID " + bookingId + " already exists.",
                    "Duplicate Booking ID",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
    }

    BookingData b = createBookingWithValidation(
            bookingId, customerId, carId,
            category, reservationDateStr,
            tripStartDateStr, days, totalKm
    );

    if (b == null) {
        // validation failed
        return;
    }

    bookingList.add(b);
    saveBookingsToFile();
    refreshBookingTable();
    clearBookingForm();

    // ✅ Success message
    JOptionPane.showMessageDialog(this,
            "Booking added successfully!",
            "Success",
            JOptionPane.INFORMATION_MESSAGE);
          
        // TODO add your handling code here:
    
        // TODO add your handling code here:
    }//GEN-LAST:event_btnAddBookingActionPerformed

    private void btnUpdateBookingActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateBookingActionPerformed
  int row = tblBookings.getSelectedRow();
    if (row == -1) {
        JOptionPane.showMessageDialog(this,
                "Please select a booking to update.",
                "No Selection",
                JOptionPane.WARNING_MESSAGE);
        return;
    }

    String bookingId = txtBookingID.getText().trim();
    String customerId = txtCustomerID.getText().trim();
    String carId = txtCarID.getText().trim();
    String category = (String) cmbCategory.getSelectedItem();
    String reservationDateStr = txtReservationDate.getText().trim();
    String tripStartDateStr   = txtStartDate.getText().trim();
    String daysStr = txtDays.getText().trim();
    String totalKmStr = txtTotalKM.getText().trim();

    if (bookingId.isEmpty() || customerId.isEmpty() || carId.isEmpty() ||
        category == null || reservationDateStr.isEmpty() ||
        tripStartDateStr.isEmpty() || daysStr.isEmpty() || totalKmStr.isEmpty()) {

        JOptionPane.showMessageDialog(this,
                "All fields must be filled.",
                "Validation Error",
                JOptionPane.WARNING_MESSAGE);
        return;
    }

    int days;
    int totalKm;
    try {
        days = Integer.parseInt(daysStr);
        totalKm = Integer.parseInt(totalKmStr);
    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this,
                "Days and Total Km must be numeric.",
                "Validation Error",
                JOptionPane.WARNING_MESSAGE);
        return;
    }

    BookingData b = createBookingWithValidation(
            bookingId, customerId, carId,
            category, reservationDateStr,
            tripStartDateStr, days, totalKm
    );

    if (b == null) {
        // date validation failed
        return;
    }

    bookingList.set(row, b);
    saveBookingsToFile();
    refreshBookingTable();
    clearBookingForm();

    // ✅ Success message
    JOptionPane.showMessageDialog(this,
            "Booking updated successfully!",
            "Success",
            JOptionPane.INFORMATION_MESSAGE);

        // TODO add your handling code here:
    }//GEN-LAST:event_btnUpdateBookingActionPerformed

    private void btnDeleteBookingActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteBookingActionPerformed
  int row = tblBookings.getSelectedRow();
    if (row == -1) {
        JOptionPane.showMessageDialog(this,
                "Select a booking to delete.",
                "No Selection",
                JOptionPane.WARNING_MESSAGE);
        return;
    }

    int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete this booking?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION);

    if (confirm == JOptionPane.YES_OPTION) {
        bookingList.remove(row);
        saveBookingsToFile();
        refreshBookingTable();
        clearBookingForm();

        // ✅ Success message
        JOptionPane.showMessageDialog(this,
                "Booking deleted successfully!",
                "Deleted",
                JOptionPane.INFORMATION_MESSAGE);
    }


        // TODO add your handling code here:
    }//GEN-LAST:event_btnDeleteBookingActionPerformed

    private void btnClearBookingActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearBookingActionPerformed
clearBookingForm();
        // TODO add your handling code here:
    }//GEN-LAST:event_btnClearBookingActionPerformed

    private void tblBookingsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblBookingsMouseClicked
int row = tblBookings.getSelectedRow();
        if (row >= 0) {
            BookingData b = bookingList.get(row);

            txtBookingID.setText(b.getBookingId());
            txtCustomerID.setText(b.getCustomerId());
            txtCarID.setText(b.getCarId());
            cmbCategory.setSelectedItem(b.getCategory());
            txtReservationDate.setText(b.getReservationDate());
            txtStartDate.setText(b.getTripStartDate());
            txtDays.setText(String.valueOf(b.getDays()));
            txtTotalKM.setText(String.valueOf(b.getTotalKm()));
        }
    
        // TODO add your handling code here:
    }//GEN-LAST:event_tblBookingsMouseClicked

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
            java.util.logging.Logger.getLogger(booking.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(booking.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(booking.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(booking.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new booking().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddBooking;
    private javax.swing.JButton btnBacktoMenu;
    private javax.swing.JButton btnClearBooking;
    private javax.swing.JButton btnDeleteBooking;
    private javax.swing.JButton btnUpdateBooking;
    private javax.swing.JComboBox<String> cmbCategory;
    private javax.swing.JLabel lblBookingID;
    private javax.swing.JLabel lblCarID;
    private javax.swing.JLabel lblCategory;
    private javax.swing.JLabel lblCustomerID;
    private javax.swing.JLabel lblDays;
    private javax.swing.JLabel lblReservationDate;
    private javax.swing.JLabel lblStartDate;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblTotalKM;
    private javax.swing.JScrollPane scrollBookings;
    private javax.swing.JTable tblBookings;
    private javax.swing.JTextField txtBookingID;
    private javax.swing.JTextField txtCarID;
    private javax.swing.JTextField txtCustomerID;
    private javax.swing.JTextField txtDays;
    private javax.swing.JTextField txtReservationDate;
    private javax.swing.JTextField txtStartDate;
    private javax.swing.JTextField txtTotalKM;
    // End of variables declaration//GEN-END:variables
}
