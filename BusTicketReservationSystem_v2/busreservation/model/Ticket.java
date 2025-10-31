package busreservation.model;

public class Ticket {
    private String ticketId;
    private String passengerName;
    private String source;
    private String destination;
    private String date;
    private String seatNumber;

    public Ticket(String ticketId, String passengerName, String source, String destination, String date, String seatNumber) {
        this.ticketId = ticketId;
        this.passengerName = passengerName;
        this.source = source;
        this.destination = destination;
        this.date = date;
        this.seatNumber = seatNumber;
    }

    public String getTicketId() { return ticketId; }
    public String getPassengerName() { return passengerName; }
    public String getSource() { return source; }
    public String getDestination() { return destination; }
    public String getDate() { return date; }
    public String getSeatNumber() { return seatNumber; }

    public String toFileString() {
        return ticketId + ", " + passengerName + ", " + source + ", " + destination + ", " + date + ", " + seatNumber;
    }

    @Override
    public String toString() {
        return "Ticket ID: " + ticketId + "\nPassenger: " + passengerName + "\nFrom: " + source + " To: " + destination + "\nDate: " + date + "\nSeat: " + seatNumber + "\n";
    }
}
