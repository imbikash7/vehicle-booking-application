

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    static List<Bus> buses = new ArrayList<>();
    static List<Booking> bookings = new ArrayList<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        buses.add(new Bus(1, true, 2));
        buses.add(new Bus(2, false, 50));

        int choice = 1;

        while (choice != 5) {

            System.out.println("\n1. Book Ticket");
            System.out.println("2. Cancel Booking");
            System.out.println("3. View All Bookings");
            System.out.println("4. View Available Seats");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    bookTicket(sc);
                    break;

                case 2:
                    cancelBooking(sc);
                    break;

                case 3:
                    viewBookings();
                    break;

                case 4:
                    viewAvailableSeats(sc);
                    break;
            }
        }
    }

    // ----bookticket---

    static void bookTicket(Scanner sc) {

        System.out.println("Booking...");
        System.out.print("Enter passenger name: ");
        String name = sc.nextLine();

        System.out.print("Enter bus number: ");
        int busNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Travel Date (yyyy-mm-dd): ");
        String dateStr = sc.nextLine();

        LocalDate date = LocalDate.parse(dateStr);

        
        for (Booking b : bookings) {
            if (b.getPassengerName().equalsIgnoreCase(name) &&
                b.getBusNumber() == busNo &&
                b.getTravelDate().equals(date)) {

                System.out.println("Duplicate booking detected.");
                return;
            }
        }

        Booking booking = new Booking(name, busNo, date);

        if (booking.isAvailable(bookings, buses)) {

            bookings.add(booking);

            System.out.println("Your booking is confirmed.");
            System.out.println("------");
            System.out.println("Travel Date: " + date);
            System.out.println("Passenger Name: " + name);
            System.out.println("Bus Number: " + busNo);
            System.out.println("-----------");

        } else {

            System.out.println("Sorry, the bus is full. Try another bus or date.");
        }
    }

    // ---cancelbooking----

    static void cancelBooking(Scanner sc) {

        System.out.print("Enter passenger name: ");
        String name = sc.nextLine();

        System.out.print("Enter travel date: ");
        LocalDate date = LocalDate.parse(sc.nextLine());

        Booking toRemove = null;

        for (Booking b : bookings) {
            if (b.getPassengerName().equalsIgnoreCase(name) &&
                b.getTravelDate().equals(date)) {

                toRemove = b;
                break;
            }
        }

        if (toRemove != null) {
            bookings.remove(toRemove);
            System.out.println("Booking cancelled successfully");
        } else {
            System.out.println("No booking found.");
        }
    }

    // ---view bookings--

    static void viewBookings() {

        System.out.println("\n---- BookingList ----");

        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }

        for (Booking b : bookings) {

            System.out.println("Passenger Name: " + b.getPassengerName());
            System.out.println("Bus Number: " + b.getBusNumber());
            System.out.println("Travel Date: " + b.getTravelDate());
            System.out.println("----");
        }
    }

    // ----available seats----

    static void viewAvailableSeats(Scanner sc) {

        System.out.print("Enter travel date (yyyy-mm-dd): ");
        LocalDate date = LocalDate.parse(sc.nextLine());

        System.out.println("\n------ Bus Seat Availability for1 " + date + " ------");

        for (Bus bus : buses) {

            int booked = 0;

            for (Booking b : bookings) {
                if (b.getBusNumber() == bus.getBusNumber() &&
                    b.getTravelDate().equals(date)) {
                    booked++;
                }
            }

            int available = bus.getCapacity();

            System.out.println("\nBus Number      : " + bus.getBusNumber());
            System.out.println("Total Capacity  : " + bus.getCapacity());
            System.out.println("Booked Seats    : " + booked);
            System.out.println("Available Seats : " + available);
    
        }
    }
}
