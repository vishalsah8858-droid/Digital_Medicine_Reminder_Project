
        package view;

import javax.swing.*;
import model.Medicine;
import database.MedicineDAO;
import java.awt.*;

public class AddMedicine extends JFrame {

    JLabel titleLabel, subtitleLabel;
    JLabel nameLabel, dosageLabel, timeLabel;

    JTextField nameField, dosageField;

    JComboBox<String> hourBox;
    JComboBox<String> minuteBox;
    JComboBox<String> amPmBox;

    JButton saveButton, backButton;

    // Logged-in user's ID
    private int userId;

    public AddMedicine(int userId) {

        this.userId = userId;

        // ================= WINDOW =================

        setTitle("Digital Medicine Reminder - Add Medicine");
        setSize(500, 500);
        setLayout(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        getContentPane().setBackground(
                Theme.BACKGROUND
        );


        // ================= MEDICAL ICON =================

        JLabel medicalIcon = new JLabel("✚");

        medicalIcon.setFont(
                new Font("Arial", Font.BOLD, 32)
        );

        medicalIcon.setForeground(
                Theme.PRIMARY
        );

        medicalIcon.setBounds(
                55, 25, 45, 40
        );

        medicalIcon.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        add(medicalIcon);


        // ================= TITLE =================

        titleLabel = new JLabel(
                "Add Medicine"
        );

        titleLabel.setFont(
                new Font("Arial", Font.BOLD, 24)
        );

        titleLabel.setForeground(
                Theme.PRIMARY
        );

        titleLabel.setBounds(
                100, 25, 300, 40
        );

        add(titleLabel);


        // ================= SUBTITLE =================

        subtitleLabel = new JLabel(
                "Enter medicine details and reminder time"
        );

        subtitleLabel.setFont(
                new Font("Arial", Font.PLAIN, 14)
        );

        subtitleLabel.setForeground(
                Theme.LIGHT_TEXT
        );

        subtitleLabel.setBounds(
                100, 65, 350, 25
        );

        add(subtitleLabel);


        // ================= FORM PANEL =================

        JPanel formPanel = new JPanel();

        formPanel.setLayout(null);

        formPanel.setBackground(
                Theme.WHITE
        );

        formPanel.setBounds(
                50, 105, 400, 300
        );

        add(formPanel);


        // ================= MEDICINE NAME =================

        nameLabel = new JLabel(
                "Medicine Name"
        );

        nameLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        nameLabel.setForeground(
                Theme.TEXT
        );

        nameLabel.setBounds(
                30, 20, 150, 25
        );

        formPanel.add(nameLabel);


        nameField = new JTextField();

        nameField.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );

        nameField.setBounds(
                30, 48, 340, 32
        );

        nameField.setBackground(
                Theme.WHITE
        );

        nameField.setBorder(
                BorderFactory.createLineBorder(
                        Theme.BORDER
                )
        );

        formPanel.add(nameField);


        // ================= DOSAGE =================

        dosageLabel = new JLabel(
                "Dosage"
        );

        dosageLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        dosageLabel.setForeground(
                Theme.TEXT
        );

        dosageLabel.setBounds(
                30, 88, 100, 25
        );

        formPanel.add(dosageLabel);


        dosageField = new JTextField();

        dosageField.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );

        dosageField.setBounds(
                30, 116, 340, 32
        );

        dosageField.setBackground(
                Theme.WHITE
        );

        dosageField.setBorder(
                BorderFactory.createLineBorder(
                        Theme.BORDER
                )
        );

        formPanel.add(dosageField);


        // ================= REMINDER TIME =================

        timeLabel = new JLabel(
                "Reminder Time"
        );

        timeLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        timeLabel.setForeground(
                Theme.TEXT
        );

        timeLabel.setBounds(
                30, 156, 180, 25
        );

        formPanel.add(timeLabel);


        // ================= HOUR =================

        String[] hours = new String[12];

        for (int i = 0; i < 12; i++) {

            hours[i] =
                    String.format(
                            "%02d",
                            i + 1
                    );
        }

        hourBox =
                new JComboBox<>(hours);

        hourBox.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );

        hourBox.setBackground(
                Theme.WHITE
        );

        hourBox.setBounds(
                30, 184, 75, 32
        );

        formPanel.add(hourBox);


        // ================= COLON =================

        JLabel colonLabel =
                new JLabel(":");

        colonLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        18
                )
        );

        colonLabel.setForeground(
                Theme.TEXT
        );

        colonLabel.setBounds(
                110, 184, 15, 32
        );

        colonLabel.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        formPanel.add(colonLabel);


        // ================= MINUTE =================

        String[] minutes = new String[60];

        for (int i = 0; i < 60; i++) {

            minutes[i] =
                    String.format(
                            "%02d",
                            i
                    );
        }

        minuteBox =
                new JComboBox<>(minutes);

        minuteBox.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );

        minuteBox.setBackground(
                Theme.WHITE
        );

        minuteBox.setBounds(
                125, 184, 75, 32
        );

        formPanel.add(minuteBox);


        // ================= AM / PM =================

        String[] periods = {
                "AM",
                "PM"
        };

        amPmBox =
                new JComboBox<>(periods);

        amPmBox.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        amPmBox.setBackground(
                Theme.WHITE
        );

        amPmBox.setBounds(
                215, 184, 100, 32
        );

        formPanel.add(amPmBox);


        // ================= SAVE BUTTON =================

        saveButton = new JButton(
                "💊  Save Medicine"
        );

        saveButton.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        saveButton.setForeground(
                Theme.WHITE
        );

        saveButton.setBackground(
                Theme.PRIMARY
        );

        saveButton.setFocusPainted(false);

        saveButton.setBorderPainted(false);

        saveButton.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        saveButton.setBounds(
                30, 235, 160, 38
        );

        formPanel.add(saveButton);


        // ================= BACK BUTTON =================

        backButton = new JButton(
                "Back"
        );

        backButton.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        backButton.setForeground(
                Theme.PRIMARY
        );

        backButton.setBackground(
                Theme.WHITE
        );

        backButton.setFocusPainted(false);

        backButton.setBorder(
                BorderFactory.createLineBorder(
                        Theme.PRIMARY
                )
        );

        backButton.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        backButton.setBounds(
                210, 235, 160, 38
        );

        formPanel.add(backButton);


        // ================= SAVE ACTION =================

        saveButton.addActionListener(e -> {

            // Get medicine details

            String name =
                    nameField.getText().trim();

            String dosage =
                    dosageField.getText().trim();


            // ================= NAME VALIDATION =================

            if (name.isEmpty()) {

                MessageBox.warning(
                        this,
                        "Please enter medicine name!"
                );

                nameField.requestFocus();

                return;
            }


            // ================= DOSAGE VALIDATION =================

            if (dosage.isEmpty()) {

                MessageBox.warning(
                        this,
                        "Please enter dosage!"
                );

                dosageField.requestFocus();

                return;
            }


            // ================= GET TIME =================

            String hour =
                    hourBox.getSelectedItem().toString();

            String minute =
                    minuteBox.getSelectedItem().toString();

            String amPm =
                    amPmBox.getSelectedItem().toString();


            // Example:
            // 08 : 30 PM

            String time =
                    hour
                            + ":"
                            + minute
                            + " "
                            + amPm;


            // ================= MEDICINE OBJECT =================

            Medicine medicine =
                    new Medicine();

            medicine.setName(name);

            medicine.setDosage(dosage);

            medicine.setTime(time);


            // ================= SAVE MEDICINE =================

            MedicineDAO dao =
                    new MedicineDAO();

            if (dao.addMedicine(
                    medicine,
                    userId
            )) {

                MessageBox.success(
                        this,
                        "Medicine Saved Successfully!\n"
                                + "Reminder Time: "
                                + time
                );


                // Clear fields

                nameField.setText("");

                dosageField.setText("");

                // Reset time

                hourBox.setSelectedIndex(0);

                minuteBox.setSelectedIndex(0);

                amPmBox.setSelectedIndex(0);

                nameField.requestFocus();

            } else {

                MessageBox.error(
                        this,
                        "Failed to Save Medicine!"
                );
            }
        });


        // ================= BACK ACTION =================

        backButton.addActionListener(e -> {

            dispose();
        });


        // ================= WINDOW =================

        setLocationRelativeTo(null);

        setVisible(true);
    }
}
