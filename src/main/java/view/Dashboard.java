
        package view;

import database.UserDAO;

import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {

    private int userId;

    JButton addMedicineButton;
    JButton viewMedicineButton;
    JButton reminderButton;
    JButton logoutButton;
    JButton deleteAccountButton;

    public Dashboard(int userId) {

        this.userId = userId;

        // ================= BACKGROUND REMINDER =================

        BackgroundReminder.start(userId);

        // ================= WINDOW =================

        setTitle("Digital Medicine Reminder - Dashboard");
        setSize(650, 560);
        setLayout(null);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        getContentPane().setBackground(
                Theme.BACKGROUND
        );

        // ================= HEADER =================

        // Medical Plus Icon
        JLabel medicalIcon =
                new JLabel("✚");

        medicalIcon.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        34
                )
        );

        medicalIcon.setForeground(
                Theme.PRIMARY
        );

        medicalIcon.setBounds(
                55, 25, 45, 45
        );

        medicalIcon.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        add(medicalIcon);


        // Main Title
        JLabel titleLabel =
                new JLabel(
                        "Digital Medicine Reminder"
                );

        titleLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        25
                )
        );

        titleLabel.setForeground(
                Theme.PRIMARY
        );

        titleLabel.setBounds(
                105, 24, 480, 40
        );

        add(titleLabel);


        // Subtitle
        JLabel subtitleLabel =
                new JLabel(
                        "Your personal medicine and health reminder"
                );

        subtitleLabel.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );

        subtitleLabel.setForeground(
                Theme.LIGHT_TEXT
        );

        subtitleLabel.setBounds(
                108, 62, 450, 25
        );

        add(subtitleLabel);


        // ================= HEADER LINE =================

        JPanel headerLine =
                new JPanel();

        headerLine.setBackground(
                Theme.BORDER
        );

        headerLine.setBounds(
                55, 98, 540, 1
        );

        add(headerLine);


        // =================================================
        // MEDICINE MANAGEMENT CARD
        // =================================================

        JPanel medicineCard =
                new JPanel();

        medicineCard.setLayout(null);

        medicineCard.setBackground(
                Theme.WHITE
        );

        medicineCard.setBounds(
                55, 120, 540, 185
        );

        medicineCard.setBorder(
                BorderFactory.createLineBorder(
                        Theme.BORDER,
                        1
                )
        );

        add(medicineCard);


        // Medicine Icon
        JLabel medicineIcon =
                new JLabel("💊");

        medicineIcon.setFont(
                new Font(
                        "Segoe UI Emoji",
                        Font.PLAIN,
                        25
                )
        );

        medicineIcon.setBounds(
                20, 15, 40, 35
        );

        medicineCard.add(
                medicineIcon
        );


        // Medicine Heading
        JLabel medicineLabel =
                new JLabel(
                        "Medicine Management"
                );

        medicineLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        18
                )
        );

        medicineLabel.setForeground(
                Theme.TEXT
        );

        medicineLabel.setBounds(
                65, 15, 300, 30
        );

        medicineCard.add(
                medicineLabel
        );


        // Medicine Description
        JLabel medicineInfo =
                new JLabel(
                        "Add, view and manage your medicines"
                );

        medicineInfo.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        12
                )
        );

        medicineInfo.setForeground(
                Theme.LIGHT_TEXT
        );

        medicineInfo.setBounds(
                65, 42, 350, 22
        );

        medicineCard.add(
                medicineInfo
        );


        // ================= ADD MEDICINE =================

        addMedicineButton =
                createButton(
                        "💊  Add Medicine",
                        Theme.PRIMARY
                );

        addMedicineButton.setBounds(
                20, 85, 245, 48
        );

        medicineCard.add(
                addMedicineButton
        );

        addMedicineButton.addActionListener(e -> {

            new AddMedicine(userId);

        });


        // ================= VIEW MEDICINE =================

        viewMedicineButton =
                createButton(
                        "📋  View Medicines",
                        Theme.SECONDARY
                );

        viewMedicineButton.setBounds(
                275, 85, 245, 48
        );

        medicineCard.add(
                viewMedicineButton
        );

        viewMedicineButton.addActionListener(e -> {

            new ViewMedicine(userId);

        });


        // =================================================
        // REMINDER CARD
        // =================================================

        JPanel reminderCard =
                new JPanel();

        reminderCard.setLayout(null);

        reminderCard.setBackground(
                Theme.WHITE
        );

        reminderCard.setBounds(
                55, 320, 540, 90
        );

        reminderCard.setBorder(
                BorderFactory.createLineBorder(
                        Theme.BORDER,
                        1
                )
        );

        add(reminderCard);


        // Reminder Icon
        JLabel reminderIcon =
                new JLabel("⏰");

        reminderIcon.setFont(
                new Font(
                        "Segoe UI Emoji",
                        Font.PLAIN,
                        25
                )
        );

        reminderIcon.setBounds(
                20, 25, 40, 35
        );

        reminderCard.add(
                reminderIcon
        );


        // Reminder Heading
        JLabel reminderText =
                new JLabel(
                        "Medicine Reminder"
                );

        reminderText.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        16
                )
        );

        reminderText.setForeground(
                Theme.TEXT
        );

        reminderText.setBounds(
                65, 12, 220, 25
        );

        reminderCard.add(
                reminderText
        );


        // Reminder Description
        JLabel reminderInfo =
                new JLabel(
                        "Check your scheduled reminders"
                );

        reminderInfo.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        12
                )
        );

        reminderInfo.setForeground(
                Theme.LIGHT_TEXT
        );

        reminderInfo.setBounds(
                65, 38, 260, 22
        );

        reminderCard.add(
                reminderInfo
        );


        // ================= OPEN REMINDER =================

        reminderButton =
                createButton(
                        "⏰  Open Reminders",
                        Theme.SECONDARY
                );

        reminderButton.setBounds(
                335, 21, 180, 45
        );

        reminderCard.add(
                reminderButton
        );

        reminderButton.addActionListener(e -> {

            new Reminder(userId);

        });


        // =================================================
        // ACCOUNT SECTION
        // =================================================

        JLabel accountLabel =
                new JLabel(
                        "👤  Account"
                );

        accountLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        16
                )
        );

        accountLabel.setForeground(
                Theme.TEXT
        );

        accountLabel.setBounds(
                55, 425, 150, 25
        );

        add(accountLabel);


        // ================= LOGOUT =================

        logoutButton =
                createButton(
                        "🚪  Logout",
                        new Color(
                                112, 128, 130
                        )
                );

        logoutButton.setBounds(
                55, 455, 245, 42
        );

        add(logoutButton);

        logoutButton.addActionListener(e -> {

            int choice =
                    JOptionPane.showConfirmDialog(
                            Dashboard.this,

                            "Are you sure you want to logout?",

                            "Logout",

                            JOptionPane.YES_NO_OPTION,

                            JOptionPane.QUESTION_MESSAGE
                    );

            if (
                    choice ==
                            JOptionPane.YES_OPTION
            ) {

                // Stop background reminder
                BackgroundReminder.stop();

                JOptionPane.showMessageDialog(
                        Dashboard.this,

                        "Logout Successful!",

                        "Logout",

                        JOptionPane.INFORMATION_MESSAGE
                );

                new Login();

                dispose();
            }
        });


        // ================= DELETE ACCOUNT =================

        deleteAccountButton =
                createButton(
                        "🗑  Delete Account",
                        Theme.DANGER
                );

        deleteAccountButton.setBounds(
                350, 455, 245, 42
        );

        add(deleteAccountButton);

        deleteAccountButton.addActionListener(e -> {

            int choice =
                    JOptionPane.showConfirmDialog(
                            Dashboard.this,

                            "Are you sure you want to delete your account?\n"
                                    + "All your medicines and reminders will also be deleted.\n"
                                    + "This action cannot be undone!",

                            "Delete Account",

                            JOptionPane.YES_NO_OPTION,

                            JOptionPane.WARNING_MESSAGE
                    );

            if (
                    choice ==
                            JOptionPane.YES_OPTION
            ) {

                UserDAO dao =
                        new UserDAO();

                boolean deleted =
                        dao.deleteAccount(
                                userId
                        );

                if (deleted) {

                    // Stop background reminder
                    BackgroundReminder.stop();

                    JOptionPane.showMessageDialog(
                            Dashboard.this,

                            "Account deleted successfully!",

                            "Account Deleted",

                            JOptionPane.INFORMATION_MESSAGE
                    );

                    new Login();

                    dispose();

                } else {

                    JOptionPane.showMessageDialog(
                            Dashboard.this,

                            "Account could not be deleted.",

                            "Delete Failed",

                            JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        });


        // =================================================
        // FOOTER
        // =================================================

        JLabel footerLabel =
                new JLabel(
                        "Stay on time • Stay healthy • Take your medicine"
                );

        footerLabel.setFont(
                new Font(
                        "Arial",
                        Font.ITALIC,
                        12
                )
        );

        footerLabel.setForeground(
                Theme.LIGHT_TEXT
        );

        footerLabel.setBounds(
                100, 505, 450, 22
        );

        footerLabel.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        add(footerLabel);


        // ================= WINDOW CENTER =================

        setLocationRelativeTo(null);

        setVisible(true);
    }


    // =================================================
    // BUTTON DESIGN
    // =================================================

    private JButton createButton(
            String text,
            Color backgroundColor
    ) {

        JButton button =
                new JButton(text);

        button.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        button.setForeground(
                Theme.WHITE
        );

        button.setBackground(
                backgroundColor
        );

        button.setFocusPainted(false);

        button.setBorderPainted(false);

        button.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        return button;
    }
}

