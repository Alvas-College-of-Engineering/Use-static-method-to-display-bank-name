package org.example;
import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    public LoginFrame() {

        setTitle("Bank Management System");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 1, 10, 10));

        JLabel title = new JLabel("Global Trust Bank", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));

        JButton createBtn = new JButton("Create Account");
        JButton dashboardBtn = new JButton("Open Dashboard");

        createBtn.addActionListener(e -> {
            new CreateAccountFrame();
        });

        dashboardBtn.addActionListener(e -> {
            new DashboardFrame();
        });

        panel.add(title);
        panel.add(createBtn);
        panel.add(dashboardBtn);

        add(panel);

        setVisible(true);
    }
}