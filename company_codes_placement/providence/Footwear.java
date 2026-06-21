class Footwear {
    // Private fields (hidden from outside)
    private String brand;
    private String type;   // e.g., Kolhapuri, Ballerina, Mule
    private double price;
    private int size;

    // Constructor
    public Footwear(String brand, String type, double price, int size) {
        this.brand = brand;
        this.type = type;
        setPrice(price);  // use setter for validation
        setSize(size);    // use setter for validation
    }

    // Getter and Setter for brand
    public String getBrand() {
        return brand;
    }
    public void setBrand(String brand) {
        this.brand = brand;
    }

    // Getter and Setter for type
    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }

    // Getter and Setter for price with validation
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            System.out.println("Invalid price. Must be non-negative.");
        }
    }

    // Getter and Setter for size with validation
    public int getSize() {
        return size;
    }
    public void setSize(int size) {
        if (size >= 30 && size <= 45) { // typical EU size range
            this.size = size;
        } else {
            System.out.println("Invalid size. Must be between 30 and 45.");
        }
    }
}
public class Main {
    public static void main(String[] args) {
        Footwear f1 = new Footwear("Aroom", "Kolhapuri", 1999.0, 37);

        System.out.println(f1.getBrand() + " " + f1.getType() + " - Size " + f1.getSize());

        f1.setPrice(-500);   // Invalid price. Must be non-negative.
        f1.setSize(50);      // Invalid size. Must be between 30 and 45.
    }
}
