import java.util.*;

interface Vehicle {
    void vehicle();
}

interface Payment {
    void pay();
}

class UPIPayment implements Payment {
    public void pay(){
        System.out.println("paid via UPI");
    }
}

class CashPayment implements Payment{
    public void pay(){
        System.out.println("paid via cash");
    }
}
class Car implements Vehicle{
    public void vehicle(){
        System.out.println("car");
    }
}

class Bike implements Vehicle{
    public void vehicle(){
        System.out.println("Bike");
    }
}

class Truck implements Vehicle{
    public void vehicle(){
        System.out.println("Truck");
    }
}


class VehcileFactory{
    public static Vehicle getVehicle(String type){
        if(type.equalsIgnoreCase("car")){
            return new Car();
        }else if(type.equalsIgnoreCase("Bike")){
            return new Bike();
        }else if(type.equalsIgnoreCase("Truck")){
            return new Truck();
        }else{
            throw new IllegalArgumentException("illegal type ----");
        }
    }
}

public class ParkingLot{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("1. Bike \n 2. Car \n 3. Truck");
        int opt = sc.nextInt();
        // String type="";

        Vehicle v = switch(opt){
            case 1 -> VehcileFactory.getVehicle("Bike");
            case 2 -> VehcileFactory.getVehicle("Car");
            case 3 -> VehcileFactory.getVehicle("Truck");
            default -> throw new IllegalArgumentException("No type defined");            
        };
        // if(opt == 1){
        //     type = "bike";
        // }else if(opt == 2){
        //     type = "car";
        // }else if(opt == 3){
        //     type = "truck";
        // }
        // Vehicle v = VehcileFactory.getVehicle(type);
        v.vehicle();
        sc.close();

        
    }
}