public class Main {
    public static void main(String[] args) {
        Footwear f1 = new Footwear("Aroom", "Kolhapuri", 1999.0, 37);
        Footwear f2 = new Footwear("Carlton London", "Ballerina", 2499.0, 36);

        Cart cart = new Cart();
        cart.addItem(f1);
        cart.addItem(f2);

        cart.showCart();
        System.out.println("Total Price: " + cart.getTotalPrice());

        cart.removeItem(f1);
        cart.showCart();
    }
}
