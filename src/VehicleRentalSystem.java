import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class VehicleRentalSystem {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        List<Vehicle> rentedVehicles = new ArrayList<>();

        System.out.println("Vehicle Rental System");
        System.out.println("1. Rent a Car");
        System.out.println("2. Rent a Bike");
        System.out.println("3. Rent a Truck");
        System.out.println("4. View Rented Vehicles");
        System.out.println("5. Exit");

        boolean keepRunning = true;
        while (keepRunning) {
            System.out.print("Enter your choice: ");

            int option;
            try {
                option = in.nextInt();
                in.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Please enter a number");
                in.nextLine();
                continue;
            }

            switch (option) {
                case 1:
                    System.out.print("Enter Car Model: ");

                    String carModel = in.nextLine();

                    System.out.print("Enter Rental Days: ");

                    int rentalDays;
                    try {
                        rentalDays = in.nextInt();
                        in.nextLine();
                    } catch (InputMismatchException e) {
                        System.out.println("Please enter a number");
                        in.nextLine();
                        continue;
                    }

                    Vehicle car = new Car(carModel, rentalDays);

                    rentedVehicles.add(car);

                    car.displayDetails();
                    break;
                case 2:
                    System.out.print("Enter Bike Brand: ");

                    String bikeBrand = in.nextLine();

                    System.out.print("Enter Rental Hours: ");

                    int rentalHours;
                    try {
                        rentalHours = in.nextInt();
                        in.nextLine();
                    } catch (InputMismatchException e) {
                        System.out.println("Please enter a number");
                        in.nextLine();
                        continue;
                    }

                    Vehicle bike = new Bike(bikeBrand, rentalHours);

                    rentedVehicles.add(bike);

                    bike.displayDetails();
                    break;
                case 3:
                    System.out.print("Enter Truck Type: ");

                    String truckType = in.nextLine();

                    System.out.print("Enter Rental Weeks: ");

                    int rentalWeeks;
                    try {
                        rentalWeeks = in.nextInt();
                        in.nextLine();
                    } catch (InputMismatchException e) {
                        System.out.println("Please enter a number");
                        in.nextLine();
                        continue;
                    }

                    Vehicle truck = new Truck(truckType, rentalWeeks);

                    rentedVehicles.add(truck);

                    truck.displayDetails();
                    break;
                case 4:
                    for (Vehicle vehicle : rentedVehicles) {
                        vehicle.displayDetails();
                    }
                    break;
                case 5:
                    keepRunning = false;
                    break;
                default:
                    System.out.println("Invalid option");
            }
        }

        System.out.println("Thank you for using the Vehicle Rental System!");
    }
}