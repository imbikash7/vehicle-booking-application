
import java.time.LocalDate;
import java.util.List;

public class Booking {

    private String passengerName;
    private int busNumber;
    private LocalDate travelDate;

    public Booking(String passengerName, int busNumber, LocalDate travelDate) {
        this.passengerName = passengerName;
        this.busNumber = busNumber;
        this.travelDate = travelDate;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public int getBusNumber() {
        return busNumber;
    }

    public LocalDate getTravelDate() {
        return travelDate;
    }

    public boolean isAvailable(List<Booking> bookings, List<Bus> buses) {

        int capacity = 0;

        for (Bus bus : buses) {
            if (bus.getBusNumber() == busNumber) {
                capacity = bus.getCapacity();
            }
        }

        int booked = 0;

        for (Booking b : bookings) {
            if (b.getBusNumber() == busNumber &&
                b.getTravelDate().equals(travelDate)) {
                booked++;
            }
        }

        return booked < capacity;
    }
}
