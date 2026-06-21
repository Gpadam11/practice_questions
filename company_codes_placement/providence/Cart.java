import java.util.ArrayList;

class Cart {
    // Private field: list of footwear items
    private ArrayList<Footwear> items = new ArrayList<>();

    // Add item to cart
    public void addItem(Footwear f) {
        items.add(f);
        System.out.println(f.getBrand() + " " + f.getType() + " added to cart.");
    }

    // Remove item from cart
    public void removeItem(Footwear f) {
        if (items.remove(f)) {
            System.out.println(f.getBrand() + " " + f.getType() + " removed from cart.");
        } else {
            System.out.println("Item not found in cart.");
        }
    }

    // Calculate total price
    public double getTotalPrice() {
        double total = 0;
        for (Footwear f : items) {
            total += f.getPrice();
        }
        return total;
    }

    // Show cart contents
    public void showCart() {
        if (items.isEmpty()) {
            System.out.println("Cart is empty.");
        } else {
            System.out.println("Cart contents:");
            for (Footwear f : items) {
                System.out.println("- " + f.getBrand() + " " + f.getType() + " (Size " + f.getSize() + ", Price " + f.getPrice() + ")");
            }
        }
    }
}