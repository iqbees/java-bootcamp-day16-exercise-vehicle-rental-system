public class Bike implements Vehicle {

    private static final double HOURLY_RATE = 10.0;

    private String brand;
    private double rentalHours;

    public Bike(String brand, double rentalHours) {
        this.brand = brand;
        this.rentalHours = rentalHours;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public double getRentalHours() {
        return rentalHours;
    }

    public void setRentalHours(double rentalHours) {
        this.rentalHours = rentalHours;
    }

    @Override
    public double calculateRentalCost() {
        return rentalHours * HOURLY_RATE;
    }

    @Override
    public void displayDetails() {
        System.out.println("Bike Brand: " + brand);
        System.out.println("Hourly Rental Rate: $" + HOURLY_RATE);
        System.out.println("Rental Hours: " + rentalHours);
        System.out.println("Rental Cost: $" + calculateRentalCost());
    }
}