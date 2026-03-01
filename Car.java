package O_Vehicle;

import java.util.Scanner;

public abstract class Car extends Vehicle {

    public int numberOfSeats;
    public String fuelType;

    @Override
    public void addVehicle() {
        super.addVehicle();

        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập số chỗ ngồi: ");
        this.numberOfSeats = Integer.parseInt(scanner.nextLine());

        System.out.print("Nhập loại nhiên liệu: ");
        this.fuelType = scanner.nextLine();
    }

    @Override
    public void updateVehicle() {
        super.updateVehicle();

        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập số chỗ ngồi mới: ");
        this.numberOfSeats = Integer.parseInt(scanner.nextLine());

        System.out.print("Nhập loại nhiên liệu mới: ");
        this.fuelType = scanner.nextLine();
    }

}
