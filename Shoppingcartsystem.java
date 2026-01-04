

public class Shoppingcartsystem
{
    private String itemName;
    private double itemPrice;
    private int quantity;
    
    public Shoppingcartsystem ( String itemName,double itemPrice,int quantity) {
    this.itemName= itemName;
    this.itemPrice= itemPrice;
    this.quantity= quantity;
    }
    
    public int getQuantity() {
        return quantity;
    }
    
    
    // Setter for quantity
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // Method to calculate total price
    public double calculateTotal() {
        return itemPrice * quantity;
    }

    
    public double calculateDiscountedTotal(double discountPercent) {
        double total = calculateTotal();
        double discountAmount = (discountPercent / 100) * total;
        return total - discountAmount;
    }

    
    public void displayCart() {
        System.out.println("Item Name: " + itemName);
        System.out.println("Item Price: " + itemPrice);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Price: " + calculateTotal());
    }
}



    
        

    
