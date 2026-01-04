
/**
 * Write a description of class BILL here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class BILL
{
    public class Main {
    public static void main(String[] args) {

        Electricity BILL  = new ElectricityBILL("Ram", 150);

        System.out.println("Consumer Name: " + BILL.getConsumerName());
        System.out.println("Units Consumed: " + BILL.getUnitsConsumed());
        System.out.println("Total Bill: ₹" + BILL.calculateBill());
    }
}
}