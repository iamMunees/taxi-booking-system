import java.util.*;

class Taxi {
    int id;
    char currentPoint = 'A';
    int totalEarnings = 0;
    List<Booking> bookings = new ArrayList<>();

    public Taxi(int id) {
        this.id = id;
    }

    public boolean isAvailable(int requestTime) {
        if (bookings.isEmpty()) return true;
        Booking lastBooking = bookings.getLast();
        return lastBooking.dropTime <= requestTime || lastBooking.cancelled;
    }

    public int calculateEarnings(char from, char to, int pickupTime) {
        int distanceKm = Math.abs(to - from) * 15;
        double fare = 100;
        if (distanceKm > 5) fare += (distanceKm - 5) * 10;
        if (pickupTime >= 21 || pickupTime <= 5) { // Night Time charges
          fare =(int) (fare*1.2);
        }return (int) fare;
    }

    public void addBooking(Booking booking) {
        bookings.add(booking);
        totalEarnings += booking.amount;
        currentPoint = booking.to;
    }

    public void cancelBooking(int bookingId) {
        for (Booking b : bookings) {
            if (b.bookingId == bookingId && !b.cancelled) {
                b.cancelled = true;
                totalEarnings -= b.amount; // Remove fare from earnings
                System.out.println("Booking " + bookingId + " cancelled for Taxi-" + id);
                return;
            }
        }
        System.out.println("Booking not found or already cancelled.");
    }
}