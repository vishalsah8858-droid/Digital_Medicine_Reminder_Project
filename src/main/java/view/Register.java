
        package view;

import database.UserDAO;
import model.User;

import javax.swing.*;
import java.awt.*;

public class Register extends JFrame {

    JLabel titleLabel;
    JLabel subtitleLabel;
    JLabel nameLabel;
    JLabel emailLabel;
    JLabel passwordLabel;

    JTextField nameField;
    JTextField emailField;
    JPasswordField passwordField;

    JButton registerButton;
    JButton loginButton;

    public Register() {

        // ================= WINDOW =================

        setTitle("Digital Medicine Reminder - Register");
        setSize(500, 500);
        setLayout(null);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        getContentPane().setBackground(
                Theme.BACKGROUND
        );


        // ================= MEDICAL ICON =================

        JLabel medicalIcon =
                new JLabel("✚");

        medicalIcon.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        32
                )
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

        titleLabel =
                new JLabel(
                        "Create New Account"
                );

        titleLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        24
                )
        );

        titleLabel.setForeground(
                Theme.PRIMARY
        );

        titleLabel.setBounds(
                100, 25, 340, 40
        );

        add(titleLabel);


        // ================= SUBTITLE =================

        subtitleLabel =
                new JLabel(
                        "Create your account to manage medicines"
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
                100, 65, 350, 25
        );

        add(subtitleLabel);


        // ================= FORM PANEL =================

        JPanel formPanel =
                new JPanel();

        formPanel.setLayout(null);

        formPanel.setBackground(
                Theme.WHITE
        );

        formPanel.setBounds(
                50, 105, 400, 300
        );

        add(formPanel);


        // ================= NAME =================

        nameLabel =
                new JLabel("Name");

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
                30, 20, 100, 25
        );

        formPanel.add(
                nameLabel
        );


        nameField =
                new JTextField();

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

        formPanel.add(
                nameField
        );


        // ================= EMAIL =================

        emailLabel =
                new JLabel("Email");

        emailLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        emailLabel.setForeground(
                Theme.TEXT
        );

        emailLabel.setBounds(
                30, 88, 100, 25
        );

        formPanel.add(
                emailLabel
        );


        emailField =
                new JTextField();

        emailField.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );

        emailField.setBounds(
                30, 116, 340, 32
        );

        emailField.setBackground(
                Theme.WHITE
        );

        emailField.setBorder(
                BorderFactory.createLineBorder(
                        Theme.BORDER
                )
        );

        formPanel.add(
                emailField
        );


        // ================= PASSWORD =================

        passwordLabel =
                new JLabel("Password");

        passwordLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        passwordLabel.setForeground(
                Theme.TEXT
        );

        passwordLabel.setBounds(
                30, 156, 100, 25
        );

        formPanel.add(
                passwordLabel
        );


        passwordField =
                new JPasswordField();

        passwordField.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );

        passwordField.setBounds(
                30, 184, 340, 32
        );

        passwordField.setBackground(
                Theme.WHITE
        );

        passwordField.setBorder(
                BorderFactory.createLineBorder(
                        Theme.BORDER
                )
        );

        formPanel.add(
                passwordField
        );


        // ================= CREATE ACCOUNT =================

        registerButton =
                new JButton(
                        "Create Account"
                );

        registerButton.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        registerButton.setForeground(
                Theme.WHITE
        );

        registerButton.setBackground(
                Theme.PRIMARY
        );

        registerButton.setFocusPainted(false);

        registerButton.setBorderPainted(false);

        registerButton.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        registerButton.setBounds(
                30, 235, 160, 38
        );

        formPanel.add(
                registerButton
        );


        // ================= BACK TO LOGIN =================

        loginButton =
                new JButton(
                        "Back to Login"
                );

        loginButton.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        loginButton.setForeground(
                Theme.PRIMARY
        );

        loginButton.setBackground(
                Theme.WHITE
        );

        loginButton.setFocusPainted(false);

        loginButton.setBorder(
                BorderFactory.createLineBorder(
                        Theme.PRIMARY
                )
        );

        loginButton.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        loginButton.setBounds(
                210, 235, 160, 38
        );

        formPanel.add(
                loginButton
        );


        // =================================================
        // REGISTER ACTION
        // =================================================

        registerButton.addActionListener(e -> {

            String name =
                    nameField
                            .getText()
                            .trim();

            String email =
                    emailField
                            .getText()
                            .trim();

            String password =
                    new String(
                            passwordField
                                    .getPassword()
                    ).trim();


            // ================= NAME VALIDATION =================

            if (name.isEmpty()) {

                MessageBox.warning(
                        Register.this,
                        "Please enter your name!"
                );

                nameField.requestFocus();

                return;
            }


            // ================= EMAIL VALIDATION =================

            if (email.isEmpty()) {

                MessageBox.warning(
                        Register.this,
                        "Please enter your email!"
                );

                emailField.requestFocus();

                return;
            }


            // ================= EMAIL FORMAT =================

            if (!email.matches(
                    "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
            )) {

                MessageBox.warning(
                        Register.this,
                        "Please enter a valid email!"
                );

                emailField.requestFocus();

                return;
            }


            // ================= PASSWORD VALIDATION =================

            if (password.isEmpty()) {

                MessageBox.warning(
                        Register.this,
                        "Please enter your password!"
                );

                passwordField.requestFocus();

                return;
            }


            // ================= PASSWORD LENGTH =================

            if (password.length() < 6) {

                MessageBox.warning(
                        Register.this,
                        "Password must be at least 6 characters!"
                );

                passwordField.requestFocus();

                return;
            }


            // =================================================
            // DATABASE
            // =================================================

            UserDAO dao =
                    new UserDAO();


            // ================= DUPLICATE EMAIL =================

            if (dao.emailExists(email)) {

                MessageBox.warning(
                        Register.this,
                        "Email already registered!"
                );

                emailField.requestFocus();

                return;
            }


            // ================= CREATE USER =================

            User user =
                    new User();

            user.setName(
                    name
            );

            user.setEmail(
                    email
            );

            user.setPassword(
                    password
            );


            // ================= SAVE USER =================

            if (
                    dao.registerUser(
                            user
                    )
            ) {

                MessageBox.success(
                        Register.this,
                        "Account Created Successfully!"
                );

                new Login();

                dispose();

            } else {

                MessageBox.error(
                        Register.this,
                        "Failed to Create Account!"
                );
            }
        });


        // =================================================
        // LOGIN ACTION
        // =================================================

        loginButton.addActionListener(e -> {

            new Login();

            dispose();

        });


        // =================================================
        // ENTER KEY
        // =================================================

        passwordField.addActionListener(e -> {

            registerButton.doClick();

        });


        // ================= CENTER WINDOW =================

        setLocationRelativeTo(null);

        setVisible(true);
    }
}

