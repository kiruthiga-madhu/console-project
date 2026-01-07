import java.sql.*;
import java.util.*;

public class VehicleDAO {

    // ADD VEHICLE
    public boolean addVehicle(Vehicle v) {

        String sql = "INSERT INTO vehicle_parking " +
                     "(vehicle_id, owner_name, vehicle_type, entry_time) " +
                     "VALUES (?, ?, ?, CURRENT_TIMESTAMP)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, v.getVehicleId());
            ps.setString(2, v.getOwnerName());
            ps.setString(3, v.getVehicleType());

            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Error adding vehicle: " + e.getMessage());
            return false;
        }
    }

    // EXIT VEHICLE
    public boolean exitVehicle(String vehicleId) {

        String sql = "UPDATE vehicle_parking " +
                     "SET exit_time = CURRENT_TIMESTAMP " +
                     "WHERE vehicle_id = ? AND exit_time IS NULL";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, vehicleId);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error exiting vehicle: " + e.getMessage());
            return false;
        }
    }

    // VIEW VEHICLES
    public List<String> getAllVehicles() {

        List<String> list = new ArrayList<>();
        String sql = "SELECT * FROM vehicle_parking";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(
                    rs.getString("vehicle_id") + " | " +
                    rs.getString("owner_name") + " | " +
                    rs.getString("vehicle_type") + " | " +
                    rs.getTimestamp("entry_time") + " | " +
                    rs.getTimestamp("exit_time")
                );
            }

        } catch (SQLException e) {
            System.out.println("Error fetching vehicles: " + e.getMessage());
        }

        return list;
    }
}
