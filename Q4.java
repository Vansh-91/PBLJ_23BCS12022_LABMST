import java.util.HashMap;

class ProductException extends Exception {
    public ProductException(String msg) {
        super(msg);
    }
}

class ProductManager {
    public HashMap<String, Double> productMap;

    public ProductManager() {
        this.productMap = new HashMap<>();
    }

    public void applyDiscount(String id, int percent) throws ProductException {
        boolean found = false;
        for (String prodId : productMap.keySet()) {
            if (prodId.equals(id)) {
                found = true;
                double currPrice = productMap.get(prodId);
                double discountFactor = percent / 100.0;
                double updatedPrice = currPrice * (1 - discountFactor);
                productMap.put(prodId, updatedPrice);
            }
        }
        if (!found) {
            throw new ProductException("Product Not Found");
        }
    }

    public void addProduct(String id, double price) {
        productMap.put(id, price);
        System.out.println("Added the Product with ID: " + id);
    }
}

public class Q4 {
    public static void main(String[] args) {
        ProductManager prodManager = new ProductManager();
        prodManager.addProduct("101", 199.99);
        try {
            prodManager.applyDiscount("101", 20);
        } catch (ProductException e) {
            e.printStackTrace();
        }

        System.out.println(prodManager.productMap.get("101"));
    }
}
