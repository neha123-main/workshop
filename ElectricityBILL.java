
public class ElectricityBILL
{
    
    private String consumerName;
    private int unitsConsumed;

    public ElectricityBILL(String consumerName, int unitsConsumed) {
        this.consumerName = consumerName;
        this.unitsConsumed = unitsConsumed;
    }

    // setter for unitsConsumed
    public void setUnitsConsumed(int unitsConsumed) {
        this.unitsConsumed = unitsConsumed;
    }

    // getter for unitsConsumed
    public int getUnitsConsumed() {
        return unitsConsumed;
    }

    // method to calculate bill
    public double calculateBill() {
        double bill;

        if (unitsConsumed <= 100) {
            bill = unitsConsumed * 5;
        } else {
            bill = (100 * 5) + ((unitsConsumed - 100) * 8);
        }

        return bill;
    }

    // getter for consumer name
    public String getConsumerName() {
        return consumerName;
    }
}



