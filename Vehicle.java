package O_Vehicle;

import java.util.Scanner;

public abstract class Vehicle implements IVehicle {

    public String id;
    public String brand;
    public String model;
    public int rentalDays;
    public double rentalPricePerDay;

    @Override
    public void displayDetails() {
        System.out.println("Mã xe (ID): " + this.id);
        System.out.println("Hãng xe (Brand): " + this.brand);
        System.out.println("Mẫu xe (Model): " + this.model);
        System.out.println("Số ngày thuê: " + this.rentalDays);
        System.out.println("Giá thuê/ngày: $" + this.rentalPricePerDay);
    }

    @Override
    public void addVehicle() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập mã xe (ID): ");
        this.id = scanner.nextLine();

        System.out.print("Nhập hãng xe (Brand): ");
        this.brand = scanner.nextLine();

        System.out.print("Nhập mẫu xe (Model): ");
        this.model = scanner.nextLine();

        System.out.print("Nhập số ngày thuê: ");
        this.rentalDays = Integer.parseInt(scanner.nextLine());

        System.out.print("Nhập giá thuê/ngày: ");
        this.rentalPricePerDay = Double.parseDouble(scanner.nextLine());
    }

    @Override
    public void updateVehicle() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("--- Cập nhật thông tin cho xe ID: " + this.id + " ---");

        // Không cho phép sửa ID để đảm bảo tính toàn vẹn dữ liệu
        System.out.print("Nhập hãng xe mới: ");
        this.brand = scanner.nextLine();

        System.out.print("Nhập mẫu xe mới: ");
        this.model = scanner.nextLine();

        System.out.print("Nhập số ngày thuê mới: ");
        this.rentalDays = Integer.parseInt(scanner.nextLine());

        System.out.print("Nhập giá thuê/ngày mới: ");
        this.rentalPricePerDay = Double.parseDouble(scanner.nextLine());
    }
}
