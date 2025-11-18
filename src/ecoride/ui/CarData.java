package ecoride.ui;

public class CarData {

    private String carId;
    private String model;
    private String category;
    private double dailyRental;
    private String availabilityStatus;
    

    public CarData(String carId, String model, String category,
                   double dailyRental, String availabilityStatus) {
        this.carId = carId;
        this.model = model;
        this.category = category;
        this.dailyRental = dailyRental;
        this.availabilityStatus = availabilityStatus;
    }

    public String getCarId() {
        return carId;
    }

    public void setCarId(String carId) {
        this.carId = carId;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getDailyRental() {
        return dailyRental;
    }

    public void setDailyRental(double dailyRental) {
        this.dailyRental = dailyRental;
    }

    public String getAvailabilityStatus() {
        return availabilityStatus;
    }

    public void setAvailabilityStatus(String availabilityStatus) {
        this.availabilityStatus = availabilityStatus;
    }
}