
        package view;

import database.UserDAO;

import javax.swing.*;
import java.awt.*;

public class Login extends JFrame {

    JLabel titleLabel;
    JLabel subtitleLabel;
    JLabel emailLabel;
    JLabel passwordLabel;

    JTextField emailField;
    JPasswordField passwordField;

    JButton loginButton;
    JButton registerButton;

    public Login() {

        // ================= WINDOW =================

        setTitle("Digital Medicine Reminder - Login");
        setSize(500, 430);
        setLayout(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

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
                        "Digital Medicine Reminder"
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
                        "Login to manage your medicines"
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
                100, 65, 300, 25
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
                50, 105, 400, 220
        );

        add(formPanel);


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
                30, 20, 100, 25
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
                30, 48, 340, 32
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
                30, 88, 100, 25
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
                30, 116, 340, 32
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


        // ================= LOGIN BUTTON =================

        loginButton =
                new JButton("Login");

        loginButton.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        loginButton.setForeground(
                Theme.WHITE
        );

        loginButton.setBackground(
                Theme.PRIMARY
        );

        loginButton.setFocusPainted(false);

        loginButton.setBorderPainted(false);

        loginButton.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        loginButton.setBounds(
                30, 165, 160, 38
        );

        formPanel.add(
                loginButton
        );


        // ================= REGISTER BUTTON =================

        registerButton =
                new JButton("Create Account");

        registerButton.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        registerButton.setForeground(
                Theme.PRIMARY
        );

        registerButton.setBackground(
                Theme.WHITE
        );

        registerButton.setFocusPainted(false);

        registerButton.setBorder(
                BorderFactory.createLineBorder(
                        Theme.PRIMARY
                )
        );

        registerButton.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        registerButton.setBounds(
                210, 165, 160, 38
        );

        formPanel.add(
                registerButton
        );


        // =================================================
        // LOGIN ACTION
        // =================================================

        loginButton.addActionListener(e -> {

            String email =
                    emailField
                            .getText()
                            .trim();

            String password =
                    new String(
                            passwordField
                                    .getPassword()
                    ).trim();


            // ================= EMAIL VALIDATION =================

            if (email.isEmpty()) {

                MessageBox.warning(
                        Login.this,
                        "Please enter your email!"
                );

                emailField.requestFocus();

                return;
            }


            // ================= PASSWORD VALIDATION =================

            if (password.isEmpty()) {

                MessageBox.warning(
                        Login.this,
                        "Please enter your password!"
                );

                passwordField.requestFocus();

                return;
            }


            // ================= LOGIN =================

            UserDAO dao =
                    new UserDAO();

            if (
                    dao.loginUser(
                            email,
                            password
                    )
            ) {

                int userId =
                        dao.getUserId(
                                email,
                                password
                        );


                // ================= SUCCESS MESSAGE =================

                MessageBox.success(
                        Login.this,
                        "Login Successful!"
                );


                new Dashboard(
                        userId
                );

                dispose();


            } else {

                // ================= ERROR MESSAGE =================

                MessageBox.error(
                        Login.this,
                        "Invalid Email or Password!"
                );
            }
        });


        // =================================================
        // REGISTER ACTION
        // =================================================

        registerButton.addActionListener(e -> {

            new Register();

            dispose();

        });


        // =================================================
        // ENTER KEY
        // =================================================

        passwordField.addActionListener(e -> {

            loginButton.doClick();

        });


        // ================= CENTER WINDOW =================

        setLocationRelativeTo(null);

        setVisible(true);
    }
}

