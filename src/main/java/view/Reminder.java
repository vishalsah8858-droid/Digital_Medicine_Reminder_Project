package view;

import database.DBConnection;

import javax.swing.*;
import javax.sound.sampled.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;

public class Reminder extends JFrame {

    JTable table;
    DefaultTableModel model;

    private Clip alarmClip;

    // Logged-in user's ID
    private int userId;

    // Already shown reminders
    private Set<String> shownReminders =
            new HashSet<>();

    // AM/PM format
    private final DateTimeFormatter displayFormatter =
            DateTimeFormatter.ofPattern("hh:mm a");


    public Reminder(int userId) {

        this.userId = userId;

        setTitle(
                "Digital Medicine Reminder - Reminder"
        );

        setSize(700, 500);

        setLayout(null);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        // ---------------- BACKGROUND ----------------

        getContentPane().setBackground(
                Theme.BACKGROUND
        );

        // ---------------- TITLE ICON ----------------

        JLabel iconLabel =
                new JLabel("⏰");

        iconLabel.setFont(
                new Font("Arial", Font.PLAIN, 28)
        );

        iconLabel.setForeground(
                Theme.PRIMARY
        );

        iconLabel.setBounds(
                55, 22, 40, 40
        );

        add(iconLabel);

        // ---------------- TITLE ----------------

        JLabel titleLabel =
                new JLabel("Medicine Reminders");

        titleLabel.setFont(
                new Font("Arial", Font.BOLD, 24)
        );

        titleLabel.setForeground(
                Theme.TEXT
        );

        titleLabel.setBounds(
                95, 22, 300, 35
        );

        add(titleLabel);

        // ---------------- INFORMATION LABEL ----------------

        JLabel infoLabel =
                new JLabel(
                        "Your scheduled medicine reminders"
                );

        infoLabel.setFont(
                new Font("Arial", Font.PLAIN, 13)
        );

        infoLabel.setForeground(
                Theme.LIGHT_TEXT
        );

        infoLabel.setBounds(
                97, 55, 350, 25
        );

        add(infoLabel);

        // ---------------- TABLE PANEL ----------------

        JPanel tablePanel =
                new JPanel();

        tablePanel.setLayout(null);

        tablePanel.setBackground(
                Theme.WHITE
        );

        tablePanel.setBounds(
                35, 95, 615, 275
        );

        tablePanel.setBorder(
                BorderFactory.createLineBorder(
                        Theme.BORDER,
                        1
                )
        );

        add(tablePanel);

        // ---------------- TABLE MODEL ----------------

        model =
                new DefaultTableModel(
                        new String[]{
                                "Medicine Name",
                                "Dosage",
                                "Reminder Time"
                        },
                        0
                ) {

                    @Override
                    public boolean isCellEditable(
                            int row,
                            int column
                    ) {
                        return false;
                    }
                };

        // ---------------- TABLE ----------------

        table =
                new JTable(model);

        table.setFont(
                new Font("Arial", Font.PLAIN, 13)
        );

        table.setForeground(
                Theme.TEXT
        );

        table.setBackground(
                Theme.WHITE
        );

        table.setRowHeight(34);

        table.setGridColor(
                Theme.BORDER
        );

        table.setShowGrid(true);

        table.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        // ---------------- TABLE HEADER ----------------

        table.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 13)
        );

        table.getTableHeader().setForeground(
                Theme.WHITE
        );

        table.getTableHeader().setBackground(
                Theme.PRIMARY
        );

        table.getTableHeader().setPreferredSize(
                new Dimension(0, 36)
        );

        // ---------------- CENTER TIME COLUMN ----------------

        DefaultTableCellRenderer centerRenderer =
                new DefaultTableCellRenderer();

        centerRenderer.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        table
                .getColumnModel()
                .getColumn(2)
                .setCellRenderer(
                        centerRenderer
                );

        // ---------------- COLUMN WIDTH ----------------

        table
                .getColumnModel()
                .getColumn(0)
                .setPreferredWidth(230);

        table
                .getColumnModel()
                .getColumn(1)
                .setPreferredWidth(180);

        table
                .getColumnModel()
                .getColumn(2)
                .setPreferredWidth(150);

        // ---------------- SCROLL PANE ----------------

        JScrollPane scrollPane =
                new JScrollPane(table);

        scrollPane.setBounds(
                10, 10, 595, 255
        );

        scrollPane.setBorder(
                BorderFactory.createEmptyBorder()
        );

        tablePanel.add(scrollPane);

        // ---------------- STATUS LABEL ----------------

        JLabel statusLabel =
                new JLabel(
                        "🔔 Reminder checking is active"
                );

        statusLabel.setFont(
                new Font("Arial", Font.PLAIN, 13)
        );

        statusLabel.setForeground(
                Theme.SUCCESS
        );

        statusLabel.setBounds(
                40, 385, 300, 25
        );

        add(statusLabel);

        // ---------------- CLOSE BUTTON ----------------

        JButton closeButton =
                new JButton("←  Close");

        closeButton.setFont(
                new Font("Arial", Font.BOLD, 13)
        );

        closeButton.setForeground(
                Theme.PRIMARY
        );

        closeButton.setBackground(
                Theme.WHITE
        );

        closeButton.setFocusPainted(false);

        closeButton.setBorder(
                BorderFactory.createLineBorder(
                        Theme.PRIMARY,
                        1
                )
        );

        closeButton.setBounds(
                415, 380, 120, 38
        );

        add(closeButton);

        // ---------------- CLOSE ACTION ----------------

        closeButton.addActionListener(e -> {

            stopAlarm();

            dispose();

        });

        // ---------------- LOAD REMINDERS ----------------

        loadReminders();

        // ---------------- START CHECKER ----------------

        startReminderChecker();

        // ---------------- WINDOW ----------------

        setLocationRelativeTo(null);

        setVisible(true);
    }


    // ==================================================
    // LOAD REMINDERS
    // ==================================================

    private void loadReminders() {

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "SELECT medicine_name, dosage, reminder_time " +
                            "FROM medicines WHERE user_id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(
                    1,
                    userId
            );

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                String name =
                        rs.getString(
                                "medicine_name"
                        );

                String dosage =
                        rs.getString(
                                "dosage"
                        );

                // Database TIME value
                // Example: 13:00:00

                Time databaseTime =
                        rs.getTime(
                                "reminder_time"
                        );

                String displayTime = "";

                if (databaseTime != null) {

                    LocalTime localTime =
                            databaseTime.toLocalTime();

                    // Convert:
                    // 13:00:00
                    //
                    // to:
                    // 01:00 PM

                    displayTime =
                            localTime.format(
                                    displayFormatter
                            );
                }

                model.addRow(
                        new Object[]{
                                name,
                                dosage,
                                displayTime
                        }
                );
            }

        } catch (Exception e) {

            e.printStackTrace();

            MessageBox.error(
                    this,
                    "Failed to load reminders!"
            );
        }
    }


    // ==================================================
    // REMINDER CHECKER
    // ==================================================

    private void startReminderChecker() {

        Timer timer =
                new Timer();

        timer.scheduleAtFixedRate(
                new TimerTask() {

                    @Override
                    public void run() {

                        // Current system time

                        LocalTime currentTime =
                                LocalTime.now();

                        String current =
                                currentTime.format(
                                        displayFormatter
                                );

                        String today =
                                LocalDate.now().toString();

                        for (
                                int i = 0;
                                i < model.getRowCount();
                                i++
                        ) {

                            String medicineTime =
                                    model.getValueAt(
                                            i,
                                            2
                                    ).toString();

                            medicineTime =
                                    medicineTime
                                            .trim()
                                            .toUpperCase();

                            // Compare:
                            //
                            // Database/UI:
                            // 01:00 PM
                            //
                            // Current:
                            // 01:00 PM

                            if (
                                    medicineTime.equals(
                                            current
                                    )
                            ) {

                                String medicineName =
                                        model.getValueAt(
                                                i,
                                                0
                                        ).toString();

                                String medicineDosage =
                                        model.getValueAt(
                                                i,
                                                1
                                        ).toString();

                                String reminderKey =
                                        today + "_" +
                                                medicineName + "_" +
                                                medicineTime;

                                // Already shown today

                                if (
                                        shownReminders
                                                .contains(
                                                        reminderKey
                                                )
                                ) {

                                    continue;
                                }

                                // Mark as shown

                                shownReminders.add(
                                        reminderKey
                                );

                                // Final variables for lambda

                                final String finalMedicineName =
                                        medicineName;

                                final String finalMedicineDosage =
                                        medicineDosage;

                                final String finalMedicineTime =
                                        medicineTime;

                                SwingUtilities.invokeLater(
                                        () -> {

                                            // Start alarm

                                            playAlarm();

                                            // Show popup

                                            MessageBox.info(
                                                    Reminder.this,
                                                    "Time to take your medicine!\n\n"
                                                            + "Medicine: "
                                                            + finalMedicineName
                                                            + "\nDosage: "
                                                            + finalMedicineDosage
                                                            + "\nTime: "
                                                            + finalMedicineTime
                                            );

                                            // Stop alarm

                                            stopAlarm();
                                        }
                                );
                            }
                        }
                    }

                },
                0,
                10000
        );
    }


    // ==================================================
    // PLAY ALARM
    // ==================================================

    private void playAlarm() {

        try {

            URL soundURL =
                    getClass()
                            .getClassLoader()
                            .getResource(
                                    "Medicine_alarm.wav"
                            );

            if (soundURL == null) {

                System.out.println(
                        "Alarm sound file not found!"
                );

                return;
            }

            System.out.println(
                    "Alarm file found: " +
                            soundURL
            );

            AudioInputStream audioStream =
                    AudioSystem
                            .getAudioInputStream(
                                    soundURL
                            );

            alarmClip =
                    AudioSystem.getClip();

            alarmClip.open(
                    audioStream
            );

            alarmClip.loop(
                    Clip.LOOP_CONTINUOUSLY
            );

            alarmClip.start();

            System.out.println(
                    "Alarm started successfully!"
            );

        } catch (Exception e) {

            e.printStackTrace();

            System.out.println(
                    "Alarm could not be played!"
            );
        }
    }


    // ==================================================
    // STOP ALARM
    // ==================================================

    private void stopAlarm() {

        if (alarmClip != null) {

            if (alarmClip.isRunning()) {

                alarmClip.stop();
            }

            if (alarmClip.isOpen()) {

                alarmClip.close();
            }

            alarmClip = null;
        }
    }
}