public class ElectronicsProduct {
    int productId;
    String name;
    double price;

    public ElectronicsProduct(int productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    void applyDiscount(double discount) {
        if(discount > 0 && discount <= 100) {
            double appliedDiscount = (price * discount)/100;
            price -= appliedDiscount;
            System.out.println("After applied discount, the price is: " + price);
        }else {
            System.out.println("Invalid discount value");
        }
    }

    double getFinalPrice() {
        return price;
    }
}
