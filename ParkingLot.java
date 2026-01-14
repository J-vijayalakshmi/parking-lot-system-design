import java.util.*;

enum VehicleType {
    Two_wheeler,
    Four_wheeler,
    trucks
}

class Vehicle {
    private String vehicleNo;
    private VehicleType type;

    public Vehicle(String vehicleNo, VehicleType type){
        this.vehicleNo = vehicleNo;
        this.type = type;
    }

    public String getVehicleNo(){
        return vehicleNo;
    }

    public VehicleType getType(){
        return type;
    }
}

class ParkingSpot {
    private int id;
    private VehicleType type;
    private boolean isOccupied;
    private Vehicle currentVehicle;

    public ParkingSpot(int id, VehicleType type) {
        this.id = id;
        this.type = type;
        this.isOccupied = false;
    }

    public boolean park(Vehicle v) {
        if (isOccupied) {
            return false;
        }
        this.currentVehicle = v;
        this.isOccupied = true;
        return true;
    }

    public void vacate() {
        this.currentVehicle = null;
        this.isOccupied = false;
    }

    public boolean isAvailable() {
        return !isOccupied;
    }
}

class Ticket {
    private String ticketNumber;
    private Vehicle vehicle;
    private ParkingSpot spot;
    private long startTime;

    public Ticket(String ticketNumber, Vehicle vehicle, ParkingSpot spot) {
        this.ticketNumber = ticketNumber;
        this.vehicle = vehicle;
        this.spot = spot;
        this.startTime = System.currentTimeMillis();
    }

    public String getTicketNumber() {
        return ticketNumber;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public ParkingSpot getSpot() {
        return spot;
    }

    public long getStartTime() {
        return startTime;
    }
}

public class ParkingLot {
    private List<ParkingSpot> twoWheelerSpots = new ArrayList<>();
    private List<ParkingSpot> fourWheelerSpots = new ArrayList<>();
    private List<ParkingSpot> truckSpots = new ArrayList<>();

    private Map<String, Ticket> activeTickets = new HashMap<>();

    public ParkingLot() {
        for (int i = 1; i <= 10; i++) {
            twoWheelerSpots.add(new ParkingSpot(i, VehicleType.Two_wheeler));
        }
        for (int i = 1; i <= 10; i++) {
            fourWheelerSpots.add(new ParkingSpot(i, VehicleType.Four_wheeler));
        }
        for (int i = 1; i <= 5; i++) {
            truckSpots.add(new ParkingSpot(i, VehicleType.trucks));
        }
    }

    static final int COST_2W_HR = 20, COST_2W_DAY = 200;
    static final int COST_4W_HR = 30, COST_4W_DAY = 300;
    static final int COST_TRUCK_HR = 50, COST_TRUCK_DAY = 500;
    
    public long calculateFee(VehicleType type, long hours) {
        if (hours == 0) hours = 1; 
        
        long days = hours / 24;
        long remainingHours = hours % 24;
        
        switch (type) {
            case Two_wheeler:
                return (days * COST_2W_DAY) + (remainingHours * COST_2W_HR);
                
            case Four_wheeler:
                return (days * COST_4W_DAY) + (remainingHours * COST_4W_HR);
                
            case trucks:
                return (days * COST_TRUCK_DAY) + (remainingHours * COST_TRUCK_HR);
                
            default:
                return 0;
        }
    }

    public void handleEntry(Scanner sc) {
        System.out.println("\n--- ENTRY ---");
        System.out.println("Select Vehicle Type: 1. Two Wheeler, 2. Four Wheeler, 3. Truck");
        int choice = sc.nextInt();
        
        VehicleType type;
        if (choice == 1) type = VehicleType.Two_wheeler;
        else if (choice == 2) type = VehicleType.Four_wheeler;
        else if (choice == 3) type = VehicleType.trucks;
        else {
            System.out.println("Invalid Choice");
            return;
        }

        ParkingSpot availableSpot = null;
        List<ParkingSpot> searchList = (type == VehicleType.Two_wheeler) ? twoWheelerSpots : 
                                     (type == VehicleType.Four_wheeler) ? fourWheelerSpots : truckSpots;

        for(ParkingSpot spot : searchList) {
            if(spot.isAvailable()) {
                availableSpot = spot;
                break;
            }
        }

        if (availableSpot == null) {
            System.out.println("Sorry, Full.");
            return;
        }

        System.out.print("Enter Number: ");
        String number = sc.next();
        Vehicle v = new Vehicle(number, type);
        availableSpot.park(v);

        String ticketId = "T-" + UUID.randomUUID().toString().substring(0, 4);
        Ticket t = new Ticket(ticketId, v, availableSpot);
        activeTickets.put(ticketId, t);

        System.out.println("Parked! Ticket ID: " + ticketId);
    }

    public void handleExit(Scanner sc) {
        System.out.println("\n--- EXIT ---");
        System.out.print("Enter Ticket ID: ");
        String tid = sc.next();

        if(!activeTickets.containsKey(tid)) {
            System.out.println("Invalid Ticket.");
            return;
        }

        Ticket t = activeTickets.get(tid);
        long endTime = System.currentTimeMillis();
        long durationMs = endTime - t.getStartTime();
        long hours = (durationMs / 1000) + 1; 

        long fee = calculateFee(t.getVehicle().getType(), hours);
        
        System.out.println("Bill for " + t.getVehicle().getVehicleNo() + ": Rs. " + fee);
        System.out.println("Pay? (yes/no)");
        if(sc.next().equalsIgnoreCase("yes")) {
            t.getSpot().vacate();
            activeTickets.remove(tid);
            System.out.println("Thank you!");
        }
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ParkingLot p = new ParkingLot();
        
        while(true) {
            System.out.println("\n1. Entry 2. Exit 3. Quit");
            int command = sc.nextInt();
            if(command == 1) p.handleEntry(sc);
            else if(command == 2) p.handleExit(sc);
            else break;
        }
    }
}
