
package O_Vehicle;

 import java.util.Scanner;

public class Truck extends Vehicle {
        public double loadCapacity;
    public double distance;

    @Override
    public void addVehicle() {
        super.addVehicle();
        
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập trọng tải (Load Capacity): ");
        this.loadCapacity = Double.parseDouble(scanner.nextLine());
        
        System.out.print("Nhập quãng đường di chuyển (Distance): ");
        this.distance = Double.parseDouble(scanner.nextLine());
    }

    @Override
    public void updateVehicle() {
        super.updateVehicle();
        
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập trọng tải mới: ");
        this.loadCapacity = Double.parseDouble(scanner.nextLine());
        
        System.out.print("Nhập quãng đường di chuyển mới: ");
        this.distance = Double.parseDouble(scanner.nextLine());
    }

    @Override
    public void displayDetails() {
       
        super.displayDetails(); 
        
        System.out.println("Trọng tải: " + this.loadCapacity + " tấn");
        System.out.println("Quãng đường: " + this.distance + " km");
        System.out.println("-----------------------------------");
    }

}