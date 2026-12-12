
abstract class Delivery {
    private String trackingNumber;

    public Delivery(String trackingNumber) {
        this.trackingNumber = trackingNumber;
    }

    public String getTrackingNumber() {
        return trackingNumber;
    }

    public abstract double calculateFee();
}

class StandardDelivery extends Delivery {
    private double baseFee;

    public StandardDelivery(String trackingNumber, double baseFee) {
        super(trackingNumber);
        this.baseFee = baseFee;
    }

    @Override
    public double calculateFee() {
        return baseFee;
    }
}

class ExpressDelivery extends Delivery {
    private double baseFee;
    private double expressSurcharge;

    public ExpressDelivery(String trackingNumber, double baseFee, double surcharge) {
        super(trackingNumber);
        this.baseFee = baseFee;
        this.expressSurcharge = surcharge;
    }

    @Override
    public double calculateFee() {
        return baseFee + expressSurcharge;
    }
}

public class DeliveryFeeCalculator {
    public static void main(String[] args) {
        Delivery[] deliveries = {
            new StandardDelivery("D101", 80),
            new ExpressDelivery("D102", 80, 50)
        };

        String[] types = {"Standard", "Express"};

        for (int i = 0; i < deliveries.length; i++) {
            System.out.printf("%s | %s | PHP %.2f%n",
                    deliveries[i].getTrackingNumber(),
                    types[i],
                    deliveries[i].calculateFee());
        }
    }
}
