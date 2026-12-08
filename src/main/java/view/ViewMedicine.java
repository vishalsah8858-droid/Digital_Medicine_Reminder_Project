
        package view;

import database.MedicineDAO;
import model.Medicine;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ViewMedicine extends JFrame {

    JTable medicineTable;
    DefaultTableModel tableModel;

    JButton deleteButton;
    JButton updateButton;
    JButton backButton;

    // Logged-in user's ID
    private int userId;

    public ViewMedicine(int userId) {

        this.userId = userId;

        setTitle("Digital Medicine Reminder - My Medicines");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        // ---------------- BACKGROUND ----------------

        getContentPane().setBackground(
                Theme.BACKGROUND
        );

        // ---------------- TITLE ICON ----------------

        JLabel iconLabel = new JLabel("✚");

        iconLabel.setFont(
                new Font("Arial", Font.BOLD, 28)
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
                new JLabel("My Medicines");

        titleLabel.setFont(
                new Font("Arial", Font.BOLD, 24)
        );

        titleLabel.setForeground(
                Theme.TEXT
        );

        titleLabel.setBounds(
                95, 22, 250, 35
        );

        add(titleLabel);

        // ---------------- SUBTITLE ----------------

        JLabel subtitleLabel =
                new JLabel(
                        "View and manage your saved medicines"
                );

        subtitleLabel.setFont(
                new Font("Arial", Font.PLAIN, 13)
        );

        subtitleLabel.setForeground(
                Theme.LIGHT_TEXT
        );

        subtitleLabel.setBounds(
                97, 55, 350, 25
        );

        add(subtitleLabel);

        // ---------------- TABLE PANEL ----------------

        JPanel tablePanel =
                new JPanel();

        tablePanel.setLayout(null);

        tablePanel.setBackground(
                Theme.WHITE
        );

        tablePanel.setBounds(
                35, 95, 615, 260
        );

        tablePanel.setBorder(
                BorderFactory.createLineBorder(
                        Theme.BORDER,
                        1
                )
        );

        add(tablePanel);

        // ---------------- TABLE ----------------

        String[] columns = {
                "ID",
                "Medicine Name",
                "Dosage",
                "Reminder Time"
        };

        tableModel =
                new DefaultTableModel(
                        columns,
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

        medicineTable =
                new JTable(tableModel);

        medicineTable.setFont(
                new Font("Arial", Font.PLAIN, 13)
        );

        medicineTable.setForeground(
                Theme.TEXT
        );

        medicineTable.setBackground(
                Theme.WHITE
        );

        medicineTable.setRowHeight(32);

        medicineTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        medicineTable.setGridColor(
                Theme.BORDER
        );

        medicineTable.setShowGrid(true);

        // ---------------- TABLE HEADER ----------------

        medicineTable.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 13)
        );

        medicineTable.getTableHeader().setForeground(
                Theme.WHITE
        );

        medicineTable.getTableHeader().setBackground(
                Theme.PRIMARY
        );

        medicineTable.getTableHeader().setPreferredSize(
                new Dimension(0, 35)
        );

        // ---------------- CENTER ALIGN ID & TIME ----------------

        DefaultTableCellRenderer centerRenderer =
                new DefaultTableCellRenderer();

        centerRenderer.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        medicineTable
                .getColumnModel()
                .getColumn(0)
                .setCellRenderer(
                        centerRenderer
                );

        medicineTable
                .getColumnModel()
                .getColumn(3)
                .setCellRenderer(
                        centerRenderer
                );

        // ---------------- COLUMN WIDTH ----------------

        medicineTable
                .getColumnModel()
                .getColumn(0)
                .setPreferredWidth(50);

        medicineTable
                .getColumnModel()
                .getColumn(1)
                .setPreferredWidth(200);

        medicineTable
                .getColumnModel()
                .getColumn(2)
                .setPreferredWidth(150);

        medicineTable
                .getColumnModel()
                .getColumn(3)
                .setPreferredWidth(130);

        // ---------------- SCROLL PANE ----------------

        JScrollPane scrollPane =
                new JScrollPane(
                        medicineTable
                );

        scrollPane.setBounds(
                10, 10, 595, 240
        );

        scrollPane.setBorder(
                BorderFactory.createEmptyBorder()
        );

        tablePanel.add(scrollPane);

        // ---------------- UPDATE BUTTON ----------------

        updateButton =
                new JButton(
                        "✎  Update Medicine"
                );

        updateButton.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13
                )
        );

        updateButton.setForeground(
                Theme.WHITE
        );

        updateButton.setBackground(
                Theme.PRIMARY
        );

        updateButton.setFocusPainted(false);

        updateButton.setBorderPainted(false);

        updateButton.setBounds(
                35, 380, 175, 38
        );

        add(updateButton);

        // ---------------- DELETE BUTTON ----------------

        deleteButton =
                new JButton(
                        "✖  Delete Medicine"
                );

        deleteButton.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13
                )
        );

        deleteButton.setForeground(
                Theme.WHITE
        );

        deleteButton.setBackground(
                Theme.DANGER
        );

        deleteButton.setFocusPainted(false);

        deleteButton.setBorderPainted(false);

        deleteButton.setBounds(
                225, 380, 175, 38
        );

        add(deleteButton);

        // ---------------- BACK BUTTON ----------------

        backButton =
                new JButton(
                        "←  Back"
                );

        backButton.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13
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
                        Theme.PRIMARY,
                        1
                )
        );

        backButton.setBounds(
                415, 380, 120, 38
        );

        add(backButton);

        // ---------------- DELETE ACTION ----------------

        deleteButton.addActionListener(e -> {

            int selectedRow =
                    medicineTable.getSelectedRow();

            if (selectedRow == -1) {

                MessageBox.warning(
                        this,
                        "Please select a medicine first!"
                );

                return;
            }

            int medicineId =
                    (int) tableModel.getValueAt(
                            selectedRow,
                            0
                    );

            int choice =
                    MessageBox.confirm(
                            this,
                            "Are you sure you want to delete this medicine?",
                            "Delete Medicine"
                    );

            if (choice ==
                    JOptionPane.YES_OPTION) {

                MedicineDAO dao =
                        new MedicineDAO();

                if (dao.deleteMedicine(
                        medicineId,
                        userId
                )) {

                    tableModel.removeRow(
                            selectedRow
                    );

                    MessageBox.success(
                            this,
                            "Medicine Deleted Successfully!"
                    );

                } else {

                    MessageBox.error(
                            this,
                            "Failed to Delete Medicine!"
                    );
                }
            }
        });

        // ---------------- UPDATE ACTION ----------------

        updateButton.addActionListener(e -> {

            int selectedRow =
                    medicineTable.getSelectedRow();

            if (selectedRow == -1) {

                MessageBox.warning(
                        this,
                        "Please select a medicine first!"
                );

                return;
            }

            int medicineId =
                    (int) tableModel.getValueAt(
                            selectedRow,
                            0
                    );

            String medicineName =
                    tableModel.getValueAt(
                            selectedRow,
                            1
                    ).toString();

            String dosage =
                    tableModel.getValueAt(
                            selectedRow,
                            2
                    ).toString();

            String reminderTime =
                    tableModel.getValueAt(
                            selectedRow,
                            3
                    ).toString();

            // =================================================
            // UPDATE PANEL
            // =================================================

            JPanel updatePanel =
                    new JPanel();

            updatePanel.setLayout(
                    new GridLayout(
                            4,
                            2,
                            8,
                            8
                    )
            );

            // ---------------- MEDICINE NAME ----------------

            JLabel nameLabel =
                    new JLabel(
                            "Medicine Name:"
                    );

            JTextField nameField =
                    new JTextField(
                            medicineName
                    );

            // ---------------- DOSAGE ----------------

            JLabel dosageLabel =
                    new JLabel(
                            "Dosage:"
                    );

            JTextField dosageField =
                    new JTextField(
                            dosage
                    );

            // ---------------- TIME VALUES ----------------

            String currentHour = "01";
            String currentMinute = "00";
            String currentAmPm = "AM";

            // Example current time:
            // 08:30 PM

            if (reminderTime != null) {

                String time =
                        reminderTime.trim();

                String[] timeParts =
                        time.split(" ");

                if (timeParts.length == 2) {

                    String[] hm =
                            timeParts[0].split(":");

                    if (hm.length == 2) {

                        currentHour =
                                hm[0];

                        currentMinute =
                                hm[1];
                    }

                    currentAmPm =
                            timeParts[1]
                                    .toUpperCase();
                }
            }

            // ---------------- HOURS ----------------

            String[] hours =
                    new String[12];

            for (int i = 0; i < 12; i++) {

                hours[i] =
                        String.format(
                                "%02d",
                                i + 1
                        );
            }

            JComboBox<String> hourBox =
                    new JComboBox<>(
                            hours
                    );

            hourBox.setSelectedItem(
                    currentHour
            );

            // ---------------- MINUTES ----------------

            String[] minutes =
                    new String[60];

            for (int i = 0; i < 60; i++) {

                minutes[i] =
                        String.format(
                                "%02d",
                                i
                        );
            }

            JComboBox<String> minuteBox =
                    new JComboBox<>(
                            minutes
                    );

            minuteBox.setSelectedItem(
                    currentMinute
            );

            // ---------------- AM / PM ----------------

            String[] periods = {
                    "AM",
                    "PM"
            };

            JComboBox<String> amPmBox =
                    new JComboBox<>(
                            periods
                    );

            if (currentAmPm.equals("PM")) {

                amPmBox.setSelectedItem(
                        "PM"
                );

            } else {

                amPmBox.setSelectedItem(
                        "AM"
                );
            }

            // ---------------- TIME PANEL ----------------

            JPanel timePanel =
                    new JPanel(
                            new FlowLayout(
                                    FlowLayout.LEFT,
                                    3,
                                    0
                            )
                    );

            timePanel.add(hourBox);

            timePanel.add(
                    new JLabel(":")
            );

            timePanel.add(minuteBox);

            timePanel.add(amPmBox);

            // ---------------- ADD COMPONENTS ----------------

            updatePanel.add(
                    nameLabel
            );

            updatePanel.add(
                    nameField
            );

            updatePanel.add(
                    dosageLabel
            );

            updatePanel.add(
                    dosageField
            );

            updatePanel.add(
                    new JLabel(
                            "Reminder Time:"
                    )
            );

            updatePanel.add(
                    timePanel
            );

            updatePanel.add(
                    new JLabel("")
            );

            updatePanel.add(
                    new JLabel(
                            "Select hour, minute and AM/PM"
                    )
            );

            // =================================================
            // SHOW UPDATE DIALOG
            // =================================================

            int result =
                    JOptionPane.showConfirmDialog(
                            this,
                            updatePanel,
                            "Update Medicine",
                            JOptionPane.OK_CANCEL_OPTION,
                            JOptionPane.PLAIN_MESSAGE
                    );

            if (result !=
                    JOptionPane.OK_OPTION) {

                return;
            }

            // =================================================
            // GET UPDATED VALUES
            // =================================================

            String newName =
                    nameField
                            .getText()
                            .trim();

            String newDosage =
                    dosageField
                            .getText()
                            .trim();

            String newHour =
                    hourBox
                            .getSelectedItem()
                            .toString();

            String newMinute =
                    minuteBox
                            .getSelectedItem()
                            .toString();

            String newAmPm =
                    amPmBox
                            .getSelectedItem()
                            .toString();

            String newTime =
                    newHour
                            + ":"
                            + newMinute
                            + " "
                            + newAmPm;

            // =================================================
            // VALIDATION
            // =================================================

            if (newName.isEmpty()) {

                MessageBox.warning(
                        this,
                        "Medicine name cannot be empty!"
                );

                return;
            }

            if (newDosage.isEmpty()) {

                MessageBox.warning(
                        this,
                        "Dosage cannot be empty!"
                );

                return;
            }

            // =================================================
            // CREATE MEDICINE OBJECT
            // =================================================

            Medicine medicine =
                    new Medicine();

            medicine.setId(
                    medicineId
            );

            medicine.setName(
                    newName
            );

            medicine.setDosage(
                    newDosage
            );

            medicine.setTime(
                    newTime
            );

            // =================================================
            // UPDATE DATABASE
            // =================================================

            MedicineDAO dao =
                    new MedicineDAO();

            if (dao.updateMedicine(
                    medicine,
                    userId
            )) {

                // ---------------- UPDATE TABLE ----------------

                tableModel.setValueAt(
                        newName,
                        selectedRow,
                        1
                );

                tableModel.setValueAt(
                        newDosage,
                        selectedRow,
                        2
                );

                tableModel.setValueAt(
                        newTime,
                        selectedRow,
                        3
                );

                MessageBox.success(
                        this,
                        "Medicine Updated Successfully!\n"
                                + "Reminder Time: "
                                + newTime
                );

            } else {

                MessageBox.error(
                        this,
                        "Failed to Update Medicine!"
                );
            }
        });

        // ---------------- BACK ACTION ----------------

        backButton.addActionListener(e -> {

            dispose();

        });

        // ---------------- LOAD MEDICINES ----------------

        loadMedicines();

        // ---------------- WINDOW ----------------

        setLocationRelativeTo(null);

        setVisible(true);
    }

    // =================================================
    // LOAD MEDICINES
    // =================================================

    private void loadMedicines() {

        MedicineDAO dao =
                new MedicineDAO();

        List<Medicine> medicines =
                dao.getMedicinesByUserId(
                        userId
                );

        for (Medicine medicine :
                medicines) {

            Object[] row = {
                    medicine.getId(),
                    medicine.getName(),
                    medicine.getDosage(),
                    medicine.getTime()
            };

            tableModel.addRow(row);
        }
    }
}

