public class ProductManager {

    public double calculateDiscount(double price, double percent) {
    return price - (price * percent / 100);
}

}
