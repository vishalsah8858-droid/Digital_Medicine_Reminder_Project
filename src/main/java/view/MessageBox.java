
        package view;

import javax.swing.*;
import java.awt.*;

public class MessageBox {

    // ================= SUCCESS =================

    public static void success(
            Component parent,
            String message
    ) {

        JOptionPane.showMessageDialog(
                parent,
                createMessagePanel(
                        "✓",
                        message,
                        Theme.SUCCESS
                ),
                "Success",
                JOptionPane.PLAIN_MESSAGE
        );
    }


    // ================= ERROR =================

    public static void error(
            Component parent,
            String message
    ) {

        JOptionPane.showMessageDialog(
                parent,
                createMessagePanel(
                        "!",
                        message,
                        Theme.DANGER
                ),
                "Error",
                JOptionPane.PLAIN_MESSAGE
        );
    }


    // ================= WARNING =================

    public static void warning(
            Component parent,
            String message
    ) {

        JOptionPane.showMessageDialog(
                parent,
                createMessagePanel(
                        "⚠",
                        message,
                        Theme.WARNING
                ),
                "Warning",
                JOptionPane.PLAIN_MESSAGE
        );
    }


    // ================= INFORMATION =================

    public static void info(
            Component parent,
            String message
    ) {

        JOptionPane.showMessageDialog(
                parent,
                createMessagePanel(
                        "ⓘ",
                        message,
                        Theme.PRIMARY
                ),
                "Information",
                JOptionPane.PLAIN_MESSAGE
        );
    }


    // ================= CONFIRMATION =================

    public static int confirm(
            Component parent,
            String message,
            String title
    ) {

        return JOptionPane.showConfirmDialog(
                parent,
                createMessagePanel(
                        "?",
                        message,
                        Theme.PRIMARY
                ),
                title,
                JOptionPane.YES_NO_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );
    }


    // =================================================
    // MESSAGE PANEL
    // =================================================

    private static JPanel createMessagePanel(
            String iconText,
            String message,
            Color iconColor
    ) {

        JPanel panel =
                new JPanel(
                        new BorderLayout(
                                15,
                                0
                        )
                );

        panel.setBackground(
                Theme.WHITE
        );

        panel.setBorder(
                BorderFactory.createEmptyBorder(
                        10,
                        10,
                        10,
                        10
                )
        );


        // ================= ICON =================

        JLabel icon =
                new JLabel(
                        iconText
                );

        icon.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        28
                )
        );

        icon.setForeground(
                iconColor
        );

        icon.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        icon.setPreferredSize(
                new Dimension(
                        40,
                        40
                )
        );

        panel.add(
                icon,
                BorderLayout.WEST
        );


        // ================= MESSAGE =================

        JLabel messageLabel =
                new JLabel(
                        "<html>"
                                + message.replace(
                                "\n",
                                "<br>"
                        )
                                + "</html>"
                );

        messageLabel.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );

        messageLabel.setForeground(
                Theme.TEXT
        );

        panel.add(
                messageLabel,
                BorderLayout.CENTER
        );


        return panel;
    }
}

