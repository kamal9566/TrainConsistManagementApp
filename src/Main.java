import java.util.ArrayList;
import java.util.List;

class main {

    public static void main(String[] args) {

        // Welcome Message
        System.out.println("=== Train Consist Management App ===");

        // Passenger Bogie List
        List<String> passengerBogies = new ArrayList<>();

        // Adding Bogies
        passengerBogies.add("Sleeper");
        passengerBogies.add("AC Chair");
        passengerBogies.add("First Class");

        // Display after insertion
        System.out.println("\nPassenger Bogies after addition:");
        System.out.println(passengerBogies);

        // Remove a bogie (AC Chair)
        passengerBogies.remove("AC Chair");

        System.out.println("\nPassenger Bogies after removal of AC Chair:");
        System.out.println(passengerBogies);

        // Check existence of Sleeper
        boolean exists = passengerBogies.contains("Sleeper");

        System.out.println("\nIs Sleeper bogie present? " + exists);

        // Final list state
        System.out.println("\nFinal Passenger Bogie List:");
        System.out.println(passengerBogies);

        // Program continues...
    }
}