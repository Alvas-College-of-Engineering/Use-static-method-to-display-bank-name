import javax.swing.*;
setLocationRelativeTo(null);

JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(8, 2, 10, 10));

JLabel accLabel = new JLabel("Account Number:");
JTextField accField = new JTextField();

JLabel nameLabel = new JLabel("Customer Name:");
JTextField nameField = new JTextField();

JLabel balanceLabel = new JLabel("Initial Balance:");
JTextField balanceField = new JTextField();

JButton createBtn = new JButton("Create Account");

        createBtn.addActionListener(e -> {

        try {
String accNo = accField.getText();
String name = nameField.getText();
double balance = Double.parseDouble(balanceField.getText());

                if (balance < 0) {
        JOptionPane.showMessageDialog(this, "Balance cannot be negative");
                    return;
                            }

BankAccount account = new BankAccount(accNo, name, balance);

AccountService service = new AccountService();

boolean success = service.createAccount(account);

                if (success) {
        JOptionPane.showMessageDialog(this, "Account Created Successfully");
                } else {
                        JOptionPane.showMessageDialog(this, "Account Creation Failed");
                }

                        } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Invalid Input");
            }
                    });

                    panel.add(accLabel);
        panel.add(accField);

        panel.add(nameLabel);
        panel.add(nameField);

        panel.add(balanceLabel);
        panel.add(balanceField);

        panel.add(new JLabel());
        panel.add(createBtn);

add(panel);

setVisible(true);
    }
            }