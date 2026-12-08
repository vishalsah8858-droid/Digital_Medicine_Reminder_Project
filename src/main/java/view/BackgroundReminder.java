package view;

import database.DBConnection;

import javax.sound.sampled.*;
import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;

public class BackgroundReminder {

    private static Timer timer;
    private static Clip currentClip;

    private static final Set<String> shownReminders =
            new HashSet<>();

    private static final DateTimeFormatter TIME_FORMAT =
            DateTimeFormatter.ofPattern("hh:mm a");

    public static void start(int userId) {

        stop();

        timer = new Timer(true);

        timer.scheduleAtFixedRate(
                new TimerTask() {

                    @Override
                    public void run() {
                        checkReminders(userId);
                    }
                },
                0,
                10 * 1000
        );
    }

    public static void stop() {

        if (timer != null) {
            timer.cancel();
            timer = null;
        }

        stopAlarm();
        shownReminders.clear();
    }

    private static void checkReminders(int userId) {

        String sql =
                "SELECT medicine_name, dosage, reminder_time " +
                        "FROM medicines WHERE user_id=?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                LocalTime now = LocalTime.now();

                String currentTime =
                        now.format(TIME_FORMAT);

                while (rs.next()) {

                    String medicineName =
                            rs.getString("medicine_name");

                    String dosage =
                            rs.getString("dosage");

                    String databaseTime =
                            rs.getString("reminder_time");

                    if (databaseTime == null) {
                        continue;
                    }

                    LocalTime reminderTime =
                            LocalTime.parse(
                                    databaseTime.length() >= 8
                                            ? databaseTime.substring(0, 8)
                                            : databaseTime
                            );

                    String displayTime =
                            reminderTime.format(TIME_FORMAT);

                    String reminderKey =
                            LocalDate.now()
                                    + "_"
                                    + medicineName
                                    + "_"
                                    + displayTime;

                    if (currentTime.equals(displayTime)
                            && !shownReminders.contains(reminderKey)) {

                        shownReminders.add(reminderKey);

                        SwingUtilities.invokeLater(() -> {

                            playAlarm();

                            MessageBox.info(
                                    null,
                                    "Medicine Reminder\n\n"
                                            + "Medicine: "
                                            + medicineName
                                            + "\nDosage: "
                                            + dosage
                                            + "\nTime: "
                                            + displayTime
                            );

                            // Popup close hone ke baad alarm OFF
                            stopAlarm();
                        });
                    }
                }

            }

        } catch (Exception e) {

            System.out.println(
                    "Background Reminder Error: "
                            + e.getMessage()
            );
        }
    }

    private static void playAlarm() {

        try {

            if (currentClip != null
                    && currentClip.isRunning()) {
                return;
            }

            java.net.URL soundURL =
                    BackgroundReminder.class
                            .getClassLoader()
                            .getResource(
                                    "Medicine_alarm.wav"
                            );

            if (soundURL == null) {

                System.out.println(
                        "Medicine_alarm.wav not found!"
                );

                return;
            }

            AudioInputStream audioStream =
                    AudioSystem.getAudioInputStream(
                            soundURL
                    );

            currentClip =
                    AudioSystem.getClip();

            currentClip.open(audioStream);

            currentClip.loop(
                    Clip.LOOP_CONTINUOUSLY
            );

            currentClip.start();

        } catch (Exception e) {

            System.out.println(
                    "Alarm Error: "
                            + e.getMessage()
            );
        }
    }

    private static void stopAlarm() {

        if (currentClip != null) {

            currentClip.stop();
            currentClip.close();
            currentClip = null;
        }
    }
}