public class Truck implements Vehicle {

    private static final double WEEKLY_RATE = 500.0;

    private String type;
    private int rentalWeeks;

    public Truck(String type, int rentalWeeks) {
        this.type = type;
        this.rentalWeeks = rentalWeeks;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getRentalWeeks() {
        return rentalWeeks;
    }

    public void setRentalWeeks(int rentalWeeks) {
        this.rentalWeeks = rentalWeeks;
    }

    @Override
    public double calculateRentalCost() {
        return rentalWeeks * WEEKLY_RATE;
    }

    @Override
    public void displayDetails() {
        System.out.println("Truck Type: " + type);
        System.out.println("Weekly Rental Rate: $" + WEEKLY_RATE);
        System.out.println("Rental Weeks: " + rentalWeeks);
        System.out.println("Rental Cost: $" + calculateRentalCost());
    }
}