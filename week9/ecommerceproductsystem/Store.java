package week9.ecommerceproductsystem;
// Store.java
public class Store {
    private Product[] inventory;
    private int count;

    public Store() {
        inventory = new Product[20];
        count = 0;
    }

    public void addProduct(Product p) {
        if(count < 20) {
            inventory[count++] = p;
            System.out.println(p.getProductId() + " added to store.");
        } else {
            System.out.println("Store inventory full.");
        }
    }

    public void sellProduct(String productId, int quantity) {
        for(int i = 0; i < count; i++) {
            if(inventory[i].getProductId().equals(productId)) {
                inventory[i].sell(quantity);
                return;
            }
        }
        System.out.println("Product not found.");
    }

    public void listLowStock() {
        System.out.println("Low Stock Products (less than 10):");
        for(int i = 0; i < count; i++) {
            if(inventory[i].getQuantityInStock() < 10) {
                inventory[i].displayProduct();
            }
        }
    }
}