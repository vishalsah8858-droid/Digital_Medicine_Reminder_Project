
package view;

import javax.swing.*;
import java.awt.*;

public class MessageBox {

    // SUCCESS MESSAGE
    public static void success(Component parent, String message) {
        JOptionPane.showMessageDialog(
                parent,
                createMessagePanel("\u2713", message, Theme.SUCCESS),
                "Success",
                JOptionPane.PLAIN_MESSAGE
        );
    }

    // ERROR MESSAGE
    public static void error(Component parent, String message) {
        JOptionPane.showMessageDialog(
                parent,
                createMessagePanel("!", message, Theme.DANGER),
                "Error",
                JOptionPane.PLAIN_MESSAGE
        );
    }

    // WARNING MESSAGE
    public static void warning(Component parent, String message) {
        JOptionPane.showMessageDialog(
                parent,
                createMessagePanel("\u26A0", message, Theme.WARNING),
                "Warning",
                JOptionPane.PLAIN_MESSAGE
        );
    }

    // INFORMATION MESSAGE
    public static void info(Component parent, String message) {
        JOptionPane.showMessageDialog(
                parent,
                createMessagePanel("\u2139", message, Theme.PRIMARY),
                "Information",
                JOptionPane.PLAIN_MESSAGE
        );
    }

    // CONFIRMATION MESSAGE
    public static int confirm(
            Component parent,
            String message,
            String title
    ) {
        return JOptionPane.showConfirmDialog(
                parent,
                createMessagePanel("?", message, Theme.PRIMARY),
                title,
                JOptionPane.YES_NO_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );
    }

    // CREATE MESSAGE PANEL
    private static JPanel createMessagePanel(
            String iconText,
            String message,
            Color iconColor
    ) {

        JPanel panel = new JPanel(new BorderLayout(15, 0));

        panel.setBackground(Theme.WHITE);
        panel.setBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );

        // ICON
        JLabel icon = new JLabel(iconText);

        icon.setFont(new Font("Arial", Font.BOLD, 28));
        icon.setForeground(iconColor);
        icon.setHorizontalAlignment(SwingConstants.CENTER);
        icon.setPreferredSize(new Dimension(40, 40));

        panel.add(icon, BorderLayout.WEST);

        // MESSAGE
        String safeMessage = escapeHtml(message);

        JLabel messageLabel = new JLabel(
                "<html>" + safeMessage.replace("\n", "<br>") + "</html>"
        );

        messageLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        messageLabel.setForeground(Theme.TEXT);

        panel.add(messageLabel, BorderLayout.CENTER);

        return panel;
    }

    // ESCAPE HTML CHARACTERS
    private static String escapeHtml(String message) {

        if (message == null) {
            return "";
        }

        return message
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
}
