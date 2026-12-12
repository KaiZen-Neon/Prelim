
abstract class RentalVehicle {
    private String plateNumber;
    private int rentalDays;

    public RentalVehicle(String plateNumber, int rentalDays) {
        if (rentalDays < 1) {
            throw new IllegalArgumentException("Rental days must be at least 1.");
        }

        this.plateNumber = plateNumber;
        this.rentalDays = rentalDays;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public int getRentalDays() {
        return rentalDays;
    }

    public abstract double calculateRentalCost();
}

class Car extends RentalVehicle {
    private double rate = 1500;

    public Car(String plate, int days) {
        super(plate, days);
    }

    @Override
    public double calculateRentalCost() {
        return rate * getRentalDays();
    }
}

class Motorcycle extends RentalVehicle {
    private double rate = 600;

    public Motorcycle(String plate, int days) {
        super(plate, days);
    }

    @Override
    public double calculateRentalCost() {
        double total = rate * getRentalDays();

        if (getRentalDays() >= 3) {
            total *= 0.90;
        }

        return total;
    }
}

class Van extends RentalVehicle {
    private double rate = 2000;
    private double cleaningFee = 500;

    public Van(String plate, int days) {
        super(plate, days);
    }

    @Override
    public double calculateRentalCost() {
        return rate * getRentalDays() + cleaningFee;
    }
}

public class VehicleRentalBillingSystem
 {
    public static void main(String[] args) {
        RentalVehicle[] vehicles = {
            new Car("C101", 3),
            new Motorcycle("M101", 3),
            new Van("V101", 3)
        };

        double total = 0;

        for (RentalVehicle v : vehicles) {
            System.out.printf("%s: PHP %,.2f%n",
                    v.getPlateNumber(), v.calculateRentalCost());

            total += v.calculateRentalCost();
        }

        System.out.printf("Combined total: PHP %,.2f%n", total);
    }
}
