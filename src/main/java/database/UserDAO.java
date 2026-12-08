package database;

import model.User;

import javax.swing.JOptionPane;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {

    // =========================================================
    // PASSWORD HASHING
    // =========================================================

    private String hashPassword(String password) {

        try {

            MessageDigest md =
                    MessageDigest.getInstance("SHA-256");

            byte[] hash =
                    md.digest(
                            password.getBytes(StandardCharsets.UTF_8)
                    );

            StringBuilder hexString =
                    new StringBuilder();

            for (byte b : hash) {

                String hex =
                        Integer.toHexString(0xff & b);

                if (hex.length() == 1) {
                    hexString.append('0');
                }

                hexString.append(hex);
            }

            return hexString.toString();

        } catch (Exception e) {

            e.printStackTrace();

            throw new RuntimeException(
                    "Password hashing failed!",
                    e
            );
        }
    }


    // =========================================================
    // REGISTER USER
    // =========================================================

    public boolean registerUser(User user) {

        boolean status = false;

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "INSERT INTO users(name, email, password) " +
                            "VALUES (?, ?, ?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(
                    1,
                    user.getName()
            );

            ps.setString(
                    2,
                    user.getEmail()
            );

            String hashedPassword =
                    hashPassword(user.getPassword());

            ps.setString(
                    3,
                    hashedPassword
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
                    "Database error! Please try again."
            );
        }

        return status;
    }


    // =========================================================
    // LOGIN USER
    // =========================================================

    public boolean loginUser(
            String email,
            String password
    ) {

        boolean status = false;

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "SELECT id FROM users " +
                            "WHERE email=? AND password=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(
                    1,
                    email
            );

            String hashedPassword =
                    hashPassword(password);

            ps.setString(
                    2,
                    hashedPassword
            );

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {
                status = true;
            }

        } catch (Exception e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    null,
                    "Database error! Please try again."
            );
        }

        return status;
    }


    // =========================================================
    // GET USER ID
    // =========================================================

    public int getUserId(
            String email,
            String password
    ) {

        int userId = -1;

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "SELECT id FROM users " +
                            "WHERE email=? AND password=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(
                    1,
                    email
            );

            String hashedPassword =
                    hashPassword(password);

            ps.setString(
                    2,
                    hashedPassword
            );

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                userId =
                        rs.getInt("id");
            }

        } catch (Exception e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    null,
                    "Database error! Please try again."
            );
        }

        return userId;
    }


    // =========================================================
    // CHECK EMAIL EXISTS
    // =========================================================

    public boolean emailExists(String email) {

        boolean exists = false;

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "SELECT id FROM users WHERE email=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(
                    1,
                    email
            );

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {
                exists = true;
            }

        } catch (Exception e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    null,
                    "Database error! Please try again."
            );
        }

        return exists;
    }


    // =========================================================
    // DELETE ACCOUNT
    // =========================================================

    public boolean deleteAccount(int userId) {

        Connection con = null;

        try {

            con =
                    DBConnection.getConnection();

            // Start transaction
            con.setAutoCommit(false);


            // -------------------------------------------------
            // STEP 1: Delete user's reminders
            // -------------------------------------------------

            String deleteReminders =
                    "DELETE FROM reminders " +
                            "WHERE medicine_id IN " +
                            "(SELECT id FROM medicines WHERE user_id = ?)";

            PreparedStatement psReminders =
                    con.prepareStatement(deleteReminders);

            psReminders.setInt(
                    1,
                    userId
            );

            psReminders.executeUpdate();


            // -------------------------------------------------
            // STEP 2: Delete user's medicines
            // -------------------------------------------------

            String deleteMedicines =
                    "DELETE FROM medicines " +
                            "WHERE user_id = ?";

            PreparedStatement psMedicines =
                    con.prepareStatement(deleteMedicines);

            psMedicines.setInt(
                    1,
                    userId
            );

            psMedicines.executeUpdate();


            // -------------------------------------------------
            // STEP 3: Delete user account
            // -------------------------------------------------

            String deleteUser =
                    "DELETE FROM users " +
                            "WHERE id = ?";

            PreparedStatement psUser =
                    con.prepareStatement(deleteUser);

            psUser.setInt(
                    1,
                    userId
            );

            int rows =
                    psUser.executeUpdate();


            // -------------------------------------------------
            // STEP 4: Commit
            // -------------------------------------------------

            if (rows > 0) {

                con.commit();

                return true;

            } else {

                con.rollback();

                return false;
            }


        } catch (Exception e) {

            e.printStackTrace();

            // If something fails, undo all changes
            try {

                if (con != null) {
                    con.rollback();
                }

            } catch (Exception rollbackException) {

                rollbackException.printStackTrace();
            }

            JOptionPane.showMessageDialog(
                    null,
                    "Database error! Account could not be deleted."
            );

            return false;


        } finally {

            try {

                if (con != null) {
                    con.setAutoCommit(true);
                }

            } catch (Exception e) {

                e.printStackTrace();
            }
        }
    }
}