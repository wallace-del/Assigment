package week9.ecommerceproductsystem;
// StoreMain.java
public class StoreMain {
    public static void main(String[] args) {
        Product p1 = new Product("P001", "Laptop", 1200, 15);
        Product p2 = new Product("P002", "Phone", 800, 8);
        Product p3 = new Product("P003", "Headphones", 150, 5);
        Product p4 = new Product("P004", "Keyboard", 60, 12);

        Store store = new Store();
        store.addProduct(p1);
        store.addProduct(p2);
        store.addProduct(p3);
        store.addProduct(p4);

        store.sellProduct("P001", 5);
        store.sellProduct("P003", 3);
        p2.restock(10);

        store.listLowStock();
    }
}