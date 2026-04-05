public class VIPTicket extends Ticket {
    public VIPTicket(Movie movie, String seatnumber, String timeMovie, String audio, String subtitle, String date) {
        super(movie, 350, seatnumber, timeMovie, audio, subtitle, date); // กำหนดราคา VIP = 350
    }

    @Override
    public int calculatePrice() {
        return super.getPrice();
    }
    @Override
    public String toString() {
        return "VIP " + super.toString();
    }
}
