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
import javax.swing.JOptionPane;

public class MedicineDAO {

    // ==================================================
    // TIME FORMATTERS
    // ==================================================

    // User interface format
    // Example: 01:00 PM
    private final DateTimeFormatter displayFormatter =
            DateTimeFormatter.ofPattern("hh:mm a");

    // Database TIME format
    // Example: 13:00:00
    private final DateTimeFormatter databaseFormatter =
            DateTimeFormatter.ofPattern("HH:mm:ss");


    // ==================================================
    // CONVERT AM/PM TO DATABASE TIME
    // ==================================================

    private String convertToDatabaseTime(String time) {

        try {

            LocalTime localTime =
                    LocalTime.parse(
                            time.trim().toUpperCase(),
                            displayFormatter
                    );

            return localTime.format(
                    databaseFormatter
            );

        } catch (Exception e) {

            e.printStackTrace();

            return null;
        }
    }


    // ==================================================
    // CONVERT DATABASE TIME TO AM/PM
    // ==================================================

    private String convertToDisplayTime(String time) {

        try {

            LocalTime localTime =
                    LocalTime.parse(
                            time,
                            databaseFormatter
                    );

            return localTime.format(
                    displayFormatter
            );

        } catch (Exception e) {

            e.printStackTrace();

            return time;
        }
    }


    // ==================================================
    // ADD MEDICINE
    // ==================================================

    public boolean addMedicine(
            Medicine medicine,
            int userId
    ) {

        boolean status = false;

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "INSERT INTO medicines " +
                            "(user_id, medicine_name, dosage, reminder_time) " +
                            "VALUES (?, ?, ?, ?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(
                    1,
                    userId
            );

            ps.setString(
                    2,
                    medicine.getName()
            );

            ps.setString(
                    3,
                    medicine.getDosage()
            );

            // Convert:
            // 01:00 PM
            //
            // to:
            // 13:00:00

            String databaseTime =
                    convertToDatabaseTime(
                            medicine.getTime()
                    );

            if (databaseTime == null) {

                JOptionPane.showMessageDialog(
                        null,
                        "Invalid reminder time!"
                );

                return false;
            }

            ps.setTime(
                    4,
                    Time.valueOf(databaseTime)
            );

            int rows =
                    ps.executeUpdate();

            if (rows > 0) {

                status = true;
            }

        } catch (Exception e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    null,
                    "Database error while adding medicine!\n"
                            + e.getMessage()
            );
        }

        return status;
    }


    // ==================================================
    // GET MEDICINES OF LOGGED-IN USER
    // ==================================================

    public List<Medicine> getMedicinesByUserId(
            int userId
    ) {

        List<Medicine> medicines =
                new ArrayList<>();

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "SELECT * FROM medicines " +
                            "WHERE user_id = ?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(
                    1,
                    userId
            );

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                Medicine medicine =
                        new Medicine();

                medicine.setId(
                        rs.getInt("id")
                );

                medicine.setName(
                        rs.getString(
                                "medicine_name"
                        )
                );

                medicine.setDosage(
                        rs.getString(
                                "dosage"
                        )
                );

                // Database:
                // 13:00:00
                //
                // Java/UI:
                // 01:00 PM

                Time databaseTime =
                        rs.getTime(
                                "reminder_time"
                        );

                if (databaseTime != null) {

                    String displayTime =
                            convertToDisplayTime(
                                    databaseTime.toString()
                            );

                    medicine.setTime(
                            displayTime
                    );

                } else {

                    medicine.setTime("");
                }

                medicines.add(
                        medicine
                );
            }

        } catch (Exception e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    null,
                    "Database error while loading medicines!\n"
                            + e.getMessage()
            );
        }

        return medicines;
    }


    // ==================================================
    // DELETE MEDICINE
    // ==================================================

    public boolean deleteMedicine(
            int medicineId,
            int userId
    ) {

        boolean status = false;

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "DELETE FROM medicines " +
                            "WHERE id = ? AND user_id = ?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(
                    1,
                    medicineId
            );

            ps.setInt(
                    2,
                    userId
            );

            int rows =
                    ps.executeUpdate();

            if (rows > 0) {

                status = true;
            }

        } catch (Exception e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    null,
                    "Database error while deleting medicine!\n"
                            + e.getMessage()
            );
        }

        return status;
    }


    // ==================================================
    // UPDATE MEDICINE
    // ==================================================

    public boolean updateMedicine(
            Medicine medicine,
            int userId
    ) {

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "UPDATE medicines " +
                            "SET medicine_name = ?, " +
                            "dosage = ?, " +
                            "reminder_time = ? " +
                            "WHERE id = ? AND user_id = ?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(
                    1,
                    medicine.getName()
            );

            ps.setString(
                    2,
                    medicine.getDosage()
            );

            // Convert:
            // 01:00 PM
            //
            // to:
            // 13:00:00

            String databaseTime =
                    convertToDatabaseTime(
                            medicine.getTime()
                    );

            if (databaseTime == null) {

                JOptionPane.showMessageDialog(
                        null,
                        "Invalid reminder time!"
                );

                return false;
            }

            ps.setTime(
                    3,
                    Time.valueOf(databaseTime)
            );

            ps.setInt(
                    4,
                    medicine.getId()
            );

            ps.setInt(
                    5,
                    userId
            );

            System.out.println(
                    "UPDATE DEBUG:"
            );

            System.out.println(
                    "Medicine ID = "
                            + medicine.getId()
            );

            System.out.println(
                    "User ID = "
                            + userId
            );

            System.out.println(
                    "Medicine Name = "
                            + medicine.getName()
            );

            System.out.println(
                    "Dosage = "
                            + medicine.getDosage()
            );

            System.out.println(
                    "Display Time = "
                            + medicine.getTime()
            );

            System.out.println(
                    "Database Time = "
                            + databaseTime
            );

            int rows =
                    ps.executeUpdate();

            System.out.println(
                    "Rows Updated = "
                            + rows
            );

            if (rows > 0) {

                return true;
            }

            JOptionPane.showMessageDialog(
                    null,
                    "Medicine could not be updated.\n"
                            + "Please check Medicine ID and User ID."
            );

            return false;

        } catch (Exception e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    null,
                    "Update Medicine Error!\n\n"
                            + e.getMessage()
            );

            return false;
        }
    }
}