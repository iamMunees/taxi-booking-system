import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TaxiBookingSystem {

    static List<Taxi> taxis = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static int customerCounter = 1;

    public static void main(String[] args) {
        System.out.print("Enter number of taxis: ");
        int numTaxis = sc.nextInt();
        initializeTaxis(numTaxis);


        while (true) {
            System.out.println("\n1. Book Taxi\n2. Display Available Taxis\n3. Cancel Booking\n4. Display Taxi Details\n5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1 -> bookTaxi();
                case 2 -> displayAvailableTaxis();
                case 3 -> cancelBooking();
                case 4 -> displayTaxiDetails();
                case 5 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }
   public static void initializeTaxis (int n){
        for (int i=1; i<=n; i++){
            taxis.add(new Taxi(i));
        }
   }

   public static void displayAvailableTaxis(){
       System.out.println("\\nAvailable Taxis:");
       for (Taxi taxi:taxis){
           String status= taxi.isAvailable(0) ?"is Available" :"busy";
           System.out.printf("Taxi-%d → Location: %c → Earnings: ₹%d → Status: %s%n",
                   taxi.currentPoint,taxi.totalEarnings,taxi.id,status);
       }
   }
   public static  void bookTaxi (){
       int customerId = customerCounter++;

       System.out.print("Enter Pickup Point (A-F): ");
       char pickup = sc.next().toUpperCase().charAt(0);
       System.out.print("Enter Drop Point (A-F): ");
       char drop = sc.next().toUpperCase().charAt(0);
       System.out.print("Enter Pickup Time (0-23): ");
       int pickupTime = sc.nextInt();

       if (pickup < 'A' || pickup > 'F' || drop < 'A' || drop > 'F') {
           System.out.println("Invalid pickup/drop location. Must be between A and F.");
           return;
       }
       if (pickup == drop) {
           System.out.println("Pickup and drop cannot be the same.");
           return;
       }
       if (pickupTime < 0 || pickupTime > 23) {
           System.out.println("Invalid pickup time. Must be between 0 and 23.");
           return;
       }

       Taxi selectedTaxi = null;
       int minDistance = Integer.MAX_VALUE;

       for (Taxi taxi : taxis) {
           if (taxi.isAvailable(pickupTime)) {
               int distance = Math.abs(taxi.currentPoint - pickup);
               if (distance < minDistance || (distance == minDistance &&
                       (selectedTaxi == null || taxi.totalEarnings < selectedTaxi.totalEarnings))) {
                   selectedTaxi = taxi;
                   minDistance = distance;
               }
           }
       }

       if (selectedTaxi == null) {
           System.out.println("Booking rejected. No taxis available.");
           return;
       }

       int dropTime = pickupTime + Math.abs(drop - pickup);
       int amount = selectedTaxi.calculateEarnings(pickup, drop, pickupTime);
       int bookingId = selectedTaxi.bookings.size() + 1;

       Booking booking = new Booking(bookingId, customerId, pickup, drop, pickupTime, dropTime, amount);
       selectedTaxi.addBooking(booking);

       System.out.println("Taxi-" + selectedTaxi.id + " is allocated. Fare: ₹" + amount);

   }
   public static void cancelBooking(){
       System.out.print("Enter Taxi ID: ");
       int taxiId = sc.nextInt();
       System.out.print("Enter Booking ID: ");
       int bookingId = sc.nextInt();

       if (taxiId < 1 || taxiId > taxis.size()) {
           System.out.println("Invalid Taxi ID.");
           return;
       }

       taxis.get(taxiId - 1).cancelBooking(bookingId);
   }

    public static void displayTaxiDetails() {
        for (Taxi taxi : taxis) {
            System.out.println("\nTaxi-" + taxi.id + " Total Earnings: ₹" + taxi.totalEarnings);
            System.out.printf("%-10s %-10s %-5s %-5s %-12s %-9s %-8s %-10s%n",
                    "BookingID", "CustomerID", "From", "To", "PickupTime", "DropTime", "Amount", "Status");
            for (Booking booking : taxi.bookings) {
                String status = booking.cancelled ? "Cancelled" : "Completed";
                System.out.printf("%-10d %-10d %-5c %-5c %-12d %-9d %-8d %-10s%n",
                        booking.bookingId, booking.customerId, booking.from, booking.to,
                        booking.pickupTime, booking.dropTime, booking.amount, status);
            }
        }
    }
}