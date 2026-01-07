import java.util.List;

public class VehicleService {

    private final VehicleDAO dao = new VehicleDAO();

    public boolean addVehicle(String id, String owner, String type) {
        Vehicle v = new Vehicle(id, owner, type);
        return dao.addVehicle(v);
    }

    public boolean exitVehicle(String id) {
        return dao.exitVehicle(id);
    }

    public void showAllVehicles() {
        List<String> vehicles = dao.getAllVehicles();
        for (String v : vehicles) {
            System.out.println(v);
        }
    }
}
