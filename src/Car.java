public class Car implements Vehicle {

    private static final double DAILY_RATE = 50.0;

    private String model;
    private int rentalDays;

    public Car(String model, int rentalDays) {
        this.model = model;
        this.rentalDays = rentalDays;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getRentalDays() {
        return rentalDays;
    }

    public void setRentalDays(int rentalDays) {
        this.rentalDays = rentalDays;
    }

    @Override
    public double calculateRentalCost() {
        return rentalDays * DAILY_RATE;
    }

    @Override
    public void displayDetails() {
        System.out.println("Car Model: " + model);
        System.out.println("Daily Rental Rate: $" + DAILY_RATE);
        System.out.println("Rental Days: " + rentalDays);
        System.out.println("Rental Cost: $" + calculateRentalCost());
    }
}