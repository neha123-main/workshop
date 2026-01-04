package WEEK9WORKSHOP;



public class Bike extends Vehicle {
    private int engineCapacity;

    
    public Bike(int vehicleId, String brand, double basePrice,
                int engineCapacity) {
        super(vehicleId, brand, basePrice);
        this.engineCapacity = engineCapacity;
    }

    
    public double calculateFinalPrice() {
        return BasePrice + super.calculateTax();
    }

    
    public void displayBikeInfo() {
        super.displayvehicleInfo();
        System.out.println("Engine Capacity: " + engineCapacity + "c");
        System.out.println("Tax: " + calculateTax());
        System.out.println("Final Price: " + calculateFinalPrice());
    }
}

    
