package ecoride.ui;

public class InvoiceData {

    private String invoiceId;
    private String bookingId;
    private String customerId;
    private String customerName;
    private String carId;
    private String carModel;
    private String category;

    private double dailyRate;
    private int noOfDays;
    private double totalKm;

    private double basePrice;
    private double extraKmCharge;
    private double discount;
    private double tax;
    private double deposit;
    private double finalAmount;

    public InvoiceData(String invoiceId, String bookingId,
                       String customerId, String customerName,
                       String carId, String carModel, String category,
                       double dailyRate, int noOfDays, double totalKm,
                       double basePrice, double extraKmCharge,
                       double discount, double tax,
                       double deposit, double finalAmount) {

        this.invoiceId = invoiceId;
        this.bookingId = bookingId;
        this.customerId = customerId;
        this.customerName = customerName;
        this.carId = carId;
        this.carModel = carModel;
        this.category = category;
        this.dailyRate = dailyRate;
        this.noOfDays = noOfDays;
        this.totalKm = totalKm;
        this.basePrice = basePrice;
        this.extraKmCharge = extraKmCharge;
        this.discount = discount;
        this.tax = tax;
        this.deposit = deposit;
        this.finalAmount = finalAmount;
    }

    // ---------- Getters & Setters ----------
    public String getInvoiceId() { return invoiceId; }
    public void setInvoiceId(String invoiceId) { this.invoiceId = invoiceId; }

    public String getBookingId() { return bookingId; }
    public void setBookingId(String bookingId) { this.bookingId = bookingId; }

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getCarId() { return carId; }
    public void setCarId(String carId) { this.carId = carId; }

    public String getCarModel() { return carModel; }
    public void setCarModel(String carModel) { this.carModel = carModel; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public double getDailyRate() { return dailyRate; }
    public void setDailyRate(double dailyRate) { this.dailyRate = dailyRate; }

    public int getNoOfDays() { return noOfDays; }
    public void setNoOfDays(int noOfDays) { this.noOfDays = noOfDays; }

    public double getTotalKm() { return totalKm; }
    public void setTotalKm(double totalKm) { this.totalKm = totalKm; }

    public double getBasePrice() { return basePrice; }
    public void setBasePrice(double basePrice) { this.basePrice = basePrice; }

    public double getExtraKmCharge() { return extraKmCharge; }
    public void setExtraKmCharge(double extraKmCharge) { this.extraKmCharge = extraKmCharge; }

    public double getDiscount() { return discount; }
    public void setDiscount(double discount) { this.discount = discount; }

    public double getTax() { return tax; }
    public void setTax(double tax) { this.tax = tax; }

    public double getDeposit() { return deposit; }
    public void setDeposit(double deposit) { this.deposit = deposit; }

    public double getFinalAmount() { return finalAmount; }
    public void setFinalAmount(double finalAmount) { this.finalAmount = finalAmount; }
}