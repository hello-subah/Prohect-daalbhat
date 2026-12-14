package dalbhat;

import java.awt.*;
import javax.swing.*;

public class Main {
    static JFrame frame = new JFrame("Daal-Bhat Restaurant");

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            frame.setSize(480, 600);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            home();
            frame.setVisible(true);
        });
    }

    static void home() {
        JTextField name = new JTextField();
        JTextField phone = new JTextField();
        show("Welcome to Daal-Bhat",
                new JLabel("Your name"), name,
                new JLabel("Phone number"), phone,
                button("Customer Login", () -> {
                    String n = name.getText().trim(), p = phone.getText().trim();
                    if (n.isEmpty() || !p.matches("\\d{11}")) {
                        msg("Enter your name and an 11 digit phone number");
                        return;
                    }
                    Restaurant.customers.putIfAbsent(p, new Customer(n, p));
                    CustomerScreen.open(Restaurant.customers.get(p));
                }),
                button("Restaurant Management", ManagerScreen::open));
    }

    // puts a title and the given parts on the window, one below another
    static void show(String title, JComponent... parts) {
        JPanel panel = new JPanel(new GridLayout(0, 1, 6, 6));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        JLabel heading = new JLabel(title, SwingConstants.CENTER);
        heading.setFont(new Font("SansSerif", Font.BOLD, 22));
        heading.setForeground(new Color(170, 70, 20));
        panel.add(heading);
        for (JComponent part : parts) panel.add(part);
        frame.setContentPane(new JScrollPane(panel));
        frame.revalidate();
        frame.repaint();
    }

    static JButton button(String text, Runnable action) {
        JButton b = new JButton(text);
        b.addActionListener(e -> action.run());
        return b;
    }

    static void msg(String text) {
        JOptionPane.showMessageDialog(frame, text);
    }
}