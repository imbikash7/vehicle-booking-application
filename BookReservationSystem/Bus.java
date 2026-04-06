
public class Bus {

    private int busNumber;
    private boolean isAC;
    private int capacity;

    public Bus(int busNumber, boolean isAC, int capacity) {
        this.busNumber = busNumber;
        this.isAC = isAC;
        this.capacity = capacity;
    }

    public int getBusNumber() {
        return busNumber;
    }

    public boolean isAC() {
        return isAC;
    }

    public int getCapacity() {
        return capacity;
    }

    public void displayBusInfo() {
        System.out.println("Bus Number: " + busNumber);
        System.out.println("AC: " + (isAC ? "Yes" : "No"));
        System.out.println("Capacity: " + capacity);
        System.out.println("--------------------------");
    }
}
