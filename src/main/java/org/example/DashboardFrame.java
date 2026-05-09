package org.example;
import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {

    public DashboardFrame() {

        setTitle("Dashboard");
        setSize(450, 300);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 2, 10, 10));

        JLabel accLabel = new JLabel("Account Number:");
        JTextField accField = new JTextField();

        JTextArea detailsArea = new JTextArea();
        detailsArea.setEditable(false);

        JButton viewBtn = new JButton("View Account");
        JButton transactionBtn = new JButton("Transaction Operations");

        AccountService service = new AccountService();

        viewBtn.addActionListener(e -> {

            BankAccount account = service.getAccount(accField.getText());

            if (account != null) {

                detailsArea.setText(
                        "Bank Name: Global Trust Bank\n" +
                                "Account Number: " + account.getAccountNumber() + "\n" +
                                "Customer Name: " + account.getCustomerName() + "\n" +
                                "Balance: " + account.getBalance()
                );

            } else {
                detailsArea.setText("Account Not Found");
            }
        });

        transactionBtn.addActionListener(e -> {
            new TransactionFrame(accField.getText());
        });

        panel.add(accLabel);
        panel.add(accField);
        panel.add(viewBtn);
        panel.add(transactionBtn);
        panel.add(detailsArea);

        add(panel);

        setVisible(true);
    }
}