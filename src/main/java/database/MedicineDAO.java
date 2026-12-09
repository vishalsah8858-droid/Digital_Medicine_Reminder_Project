
package database;

import model.Medicine;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Time;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.swing.JOptionPane;

public class MedicineDAO {

    private static final DateTimeFormatter DISPLAY_FORMATTER =
            DateTimeFormatter.ofPattern("hh:mm a", Locale.ENGLISH);

    private static final DateTimeFormatter DATABASE_FORMATTER =
            DateTimeFormatter.ofPattern("HH:mm:ss", Locale.ENGLISH);

    // Convert AM/PM time into database time
    private String convertToDatabaseTime(String time) {

        try {
            LocalTime localTime = LocalTime.parse(
                    time.trim().toUpperCase(Locale.ENGLISH),
                    DISPLAY_FORMATTER
            );

            return localTime.format(DATABASE_FORMATTER);

        } catch (Exception e) {
            return null;
        }
    }

    // Convert database time into AM/PM format
    private String convertToDisplayTime(String time) {

        try {
            LocalTime localTime = LocalTime.parse(
                    time,
                    DATABASE_FORMATTER
            );

            return localTime.format(DISPLAY_FORMATTER);

        } catch (Exception e) {
            return time;
        }
    }

    // ADD MEDICINE
    public boolean addMedicine(Medicine medicine, int userId) {

        if (medicine == null) {
            return false;
        }

        String databaseTime = convertToDatabaseTime(medicine.getTime());

        if (databaseTime == null) {
            JOptionPane.showMessageDialog(null, "Invalid reminder time!");
            return false;
        }

        String sql = "INSERT INTO medicines " +
                "(user_id, medicine_name, dosage, reminder_time) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                throw new Exception("Database connection is not available.");
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, userId);
                ps.setString(2, medicine.getName());
                ps.setString(3, medicine.getDosage());
                ps.setTime(4, Time.valueOf(databaseTime));

                return ps.executeUpdate() > 0;
            }

        } catch (Exception e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    null,
                    "Database error while adding medicine!\n" + e.getMessage()
            );

            return false;
        }
    }

    // GET MEDICINES OF LOGGED-IN USER
    public List<Medicine> getMedicinesByUserId(int userId) {

        List<Medicine> medicines = new ArrayList<>();

        String sql = "SELECT * FROM medicines WHERE user_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                throw new Exception("Database connection is not available.");
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, userId);

                try (ResultSet rs = ps.executeQuery()) {

                    while (rs.next()) {

                        Medicine medicine = new Medicine();

                        medicine.setId(rs.getInt("id"));
                        medicine.setName(rs.getString("medicine_name"));
                        medicine.setDosage(rs.getString("dosage"));

                        Time databaseTime = rs.getTime("reminder_time");

                        if (databaseTime != null) {
                            medicine.setTime(
                                    convertToDisplayTime(databaseTime.toString())
                            );
                        } else {
                            medicine.setTime("");
                        }

                        medicines.add(medicine);
                    }
                }
            }

        } catch (Exception e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    null,
                    "Database error while loading medicines!\n" + e.getMessage()
            );
        }

        return medicines;
    }

    // DELETE MEDICINE
    public boolean deleteMedicine(int medicineId, int userId) {

        String sql = "DELETE FROM medicines WHERE id = ? AND user_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                throw new Exception("Database connection is not available.");
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, medicineId);
                ps.setInt(2, userId);

                return ps.executeUpdate() > 0;
            }

        } catch (Exception e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    null,
                    "Database error while deleting medicine!\n" + e.getMessage()
            );

            return false;
        }
    }

    // UPDATE MEDICINE
    public boolean updateMedicine(Medicine medicine, int userId) {

        if (medicine == null) {
            return false;
        }

        String databaseTime = convertToDatabaseTime(medicine.getTime());

        if (databaseTime == null) {
            JOptionPane.showMessageDialog(null, "Invalid reminder time!");
            return false;
        }

        String sql = "UPDATE medicines SET " +
                "medicine_name = ?, " +
                "dosage = ?, " +
                "reminder_time = ? " +
                "WHERE id = ? AND user_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                throw new Exception("Database connection is not available.");
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, medicine.getName());
                ps.setString(2, medicine.getDosage());
                ps.setTime(3, Time.valueOf(databaseTime));
                ps.setInt(4, medicine.getId());
                ps.setInt(5, userId);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    return true;
                }

                JOptionPane.showMessageDialog(
                        null,
                        "Medicine could not be updated.\n" +
                                "Please check Medicine ID and User ID."
                );

                return false;
            }

        } catch (Exception e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    null,
                    "Update Medicine Error!\n\n" + e.getMessage()
            );

            return false;
        }
    }
}
