import javax.swing.*;
            try {
double amount = Double.parseDouble(amountField.getText());

boolean success = service.deposit(accountNumber, amount);

                if (success) {
BankAccount account = service.getAccount(accountNumber);
                    resultArea.setText("Deposit Successful\nCurrent Balance: " + account.getBalance());
        } else {
        resultArea.setText("Deposit Failed");
                }

                        } catch (Exception ex) {
        resultArea.setText("Invalid Amount");
            }
                    });

                    withdrawBtn.addActionListener(e -> {

        try {
double amount = Double.parseDouble(amountField.getText());

boolean success = service.withdraw(accountNumber, amount);

                if (success) {
BankAccount account = service.getAccount(accountNumber);
                    resultArea.setText("Withdrawal Successful\nCurrent Balance: " + account.getBalance());
        } else {
        resultArea.setText("Insufficient Balance or Failed Transaction");
                }

                        } catch (Exception ex) {
        resultArea.setText("Invalid Amount");
            }
                    });

                    checkBtn.addActionListener(e -> {

BankAccount account = service.getAccount(accountNumber);

            if (account != null) {
        resultArea.setText("Current Balance: " + account.getBalance());
        } else {
        resultArea.setText("Account Not Found");
            }
                    });

                    panel.add(amountLabel);
        panel.add(amountField);

        panel.add(depositBtn);
        panel.add(withdrawBtn);

        panel.add(checkBtn);
        panel.add(new JLabel());

        panel.add(resultArea);

add(panel);

setVisible(true);
    }
            }