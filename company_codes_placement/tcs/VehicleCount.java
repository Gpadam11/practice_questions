import java.util.*;

public class VehicleCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int V = sc.nextInt(); // Total Vehicles
        int W = sc.nextInt(); // Total Wheels

        // Logic: 2x + 4y = W and x + y = V
        // Therefore: 2x + 4(V - x) = W  => 4V - 2x = W => 2x = 4V - W
        // x = (4V - W) / 2
        
        // Constraint check: W must be even, W >= 2*V, and W <= 4*V
        if (W >= 2 && (W % 2 == 0) && V < W) {
            int fourWheeler = (W - 2 * V) / 2;
            int twoWheeler = V - fourWheeler;
            System.out.println("TW=" + twoWheeler + " FW=" + fourWheeler);
        } else {
            System.out.println("INVALID INPUT");
        }
    }
}