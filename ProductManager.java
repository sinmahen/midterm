public class ProductManager {
    // This method calculates the final price after applying a discount percentage.
    public double calculateDiscount(double price, double percent) {
    return price - (price * percent / 100);
}

}
