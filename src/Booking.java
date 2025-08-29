public class Booking {
    int bookingId, customerId, pickupTime, dropTime, amount;
    char from, to;
    boolean cancelled = false;

    public Booking(int bookingId,int customerId,char from,char to,int pickupTime,int dropTime,int amount){
       this.bookingId=bookingId;
       this.from=from;
       this.to=to;
       this.customerId=customerId;
       this.pickupTime=pickupTime;
       this.dropTime=dropTime;
       this.amount=amount;
    }
}
