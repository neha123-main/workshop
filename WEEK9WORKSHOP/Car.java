package WEEK9WORKSHOP;



public class Car extends Vehicle {
    private int numberOfDoors;
    private String fuelType;

    public Car(int vehicleId, String brand, double BasePrice,
               int numberOfDoors, String fuelType) {
        super(vehicleId, brand, BasePrice);
        this.numberOfDoors = numberOfDoors;
        this.fuelType = fuelType;
    }

    public double calculateFinalPrice() {
        double tax = super.calculateTax();
        double luxuryCharge = BasePrice * 0.05;
        return BasePrice + tax + luxuryCharge;
    }

    public void DisplayCarInfo() {
        super.displayvehicleInfo();
        System.out.println("Number of Doors: " + numberOfDoors);
        System.out.println("Fuel Type: " + fuelType);
        System.out.println("Tax: " + calculateTax());
        System.out.println("Final Price: " + calculateFinalPrice());
    }
}

