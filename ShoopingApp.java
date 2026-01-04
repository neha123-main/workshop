
/**
 * Write a description of class ShoopingApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ShoopingApp
{
    public class ShoppingApp {
    public static void main(String[] args) {
        // Create object of ShoppingCart
        Shoppingcartsystem = new ShoppingCart("Laptop", 60000, 2);

        // Display cart details
        cart.displayCart();

        // Update quantity
        cart.setQuantity(3);
        System.out.println("\nAfter updating quantity:");
        cart.displayCart();

        // Calculate discounted price
        double discountedTotal = cart.calculateDiscountedTotal(10);
        System.out.println("\nTotal Price after 10% discount: " + discountedTotal);
    }
}



}