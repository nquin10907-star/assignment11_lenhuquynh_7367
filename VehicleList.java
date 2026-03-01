package O_Vehicle;

import java.util.ArrayList;

public class VehicleList {

    public ArrayList<Vehicle> vehicleList;

    public VehicleList() {
        this.vehicleList = new ArrayList<>();
    }

    public void addVehicle(Vehicle vehicle) {
        this.vehicleList.add(vehicle);
        System.out.println("Đã thêm xe thành công vào danh sách!");
    }

    public void updateVehicleById(String id) {
        for (Vehicle vehicle : vehicleList) {

            if (vehicle.id.equals(id)) {
                vehicle.updateVehicle();
                return;
            }
        }
        System.out.println("Lỗi: Không tìm thấy xe nào có ID là '" + id + "'.");
    }

    public void deleteVehicleById(String id) {
        for (int i = 0; i < vehicleList.size(); i++) {
            if (vehicleList.get(i).id.equals(id)) {
                vehicleList.remove(i);
                System.out.println("Đã xóa thành công xe có ID: " + id);
                return;
            }
        }
        System.out.println("Lỗi: Không tìm thấy xe nào có ID là '" + id + "' để xóa.");
    }

    public void findVehicleById(String id) {
        for (Vehicle vehicle : vehicleList) {
            if (vehicle.id.equals(id)) {
                System.out.println("--- THÔNG TIN XE TÌM THẤY ---");
                vehicle.displayDetails();
                return;
            }
        }
        System.out.println("Lỗi: Không tìm thấy xe nào có ID là '" + id + "'.");
    }

    public void displayAllVehicles() {
        if (vehicleList.isEmpty()) {
            System.out.println("Danh sách xe hiện đang trống!");
            return;
        }

        System.out.println("=== DANH SÁCH TOÀN BỘ XE ===");
        for (Vehicle vehicle : vehicleList) {
            vehicle.displayDetails();
        }
    }
}
