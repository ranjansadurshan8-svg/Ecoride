package ecoride.ui;

public class BookingData {

    private String bookingId;
    private String customerId;
    private String carId;
    private String category;
    private String reservationDate;
    private String tripStartDate;
    private int days;
    private int totalKm;

    public BookingData(String bookingId, String customerId, String carId,
                       String category, String reservationDate, String tripStartDate,
                       int days, int totalKm) {

        this.bookingId = bookingId;
        this.customerId = customerId;
        this.carId = carId;
        this.category = category;
        this.reservationDate = reservationDate;
        this.tripStartDate = tripStartDate;
        this.days = days;
        this.totalKm = totalKm;
    }

    public String getBookingId() { return bookingId; }
    public void setBookingId(String bookingId) { this.bookingId = bookingId; }

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }

    public String getCarId() { return carId; }
    public void setCarId(String carId) { this.carId = carId; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getReservationDate() { return reservationDate; }
    public void setReservationDate(String reservationDate) { this.reservationDate = reservationDate; }

    public String getTripStartDate() { return tripStartDate; }
    public void setTripStartDate(String tripStartDate) { this.tripStartDate = tripStartDate; }

    public int getDays() { return days; }
    public void setDays(int days) { this.days = days; }

    public int getTotalKm() { return totalKm; }
    public void setTotalKm(int totalKm) { this.totalKm = totalKm; }
}