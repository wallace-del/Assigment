package week9.ecommerceproductsystem;
// Product.java
public class Product {
    private String productId;
    private String name;
    private double price;
    private int quantityInStock;

    public Product(String productId, String name, double price, int quantityInStock) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.quantityInStock = quantityInStock;
    }

    // Getters
    public String getProductId() { return productId; }
    public int getQuantityInStock() { return quantityInStock; }

    public void updatePrice(double newPrice) {
        price = newPrice;
        System.out.println("Price of " + name + " updated to " + price);
    }

    public void sell(int quantity) {
        if(quantity <= quantityInStock) {
            quantityInStock -= quantity;
            System.out.println(quantity + " units of " + name + " sold.");
        } else {
            System.out.println("Not enough stock for " + name);
        }
    }

    public void restock(int quantity) {
        quantityInStock += quantity;
        System.out.println(quantity + " units of " + name + " restocked.");
    }

    public void displayProduct() {
        System.out.println("ID: " + productId + ", Name: " + name + ", Price: " + price + ", Stock: " + quantityInStock);
    }
}