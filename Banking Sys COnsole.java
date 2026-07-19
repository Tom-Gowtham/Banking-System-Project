import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class BankAccount {
    private String accountHolder;
    private double balance;

    public BankAccount(String accountHolder, double initialBalance) {
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            JOptionPane.showMessageDialog(null, "₹" + amount + " deposited successfully!");
        } else {
            JOptionPane.showMessageDialog(null, "Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            JOptionPane.showMessageDialog(null, "₹" + amount + " withdrawn successfully!");
        } else {
            JOptionPane.showMessageDialog(null, "Insufficient balance or invalid amount.");
        }
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountHolder() {
        return accountHolder;
    }
}

public class BankingSystemGUI {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("THAMIZH", 5000);

        JFrame frame = new JFrame("Banking System");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(5, 1));

        JButton depositBtn = new JButton("Deposit");
        JButton withdrawBtn = new JButton("Withdraw");
        JButton balanceBtn = new JButton("Check Balance");
        JButton infoBtn = new JButton("Account Info");
        JButton exitBtn = new JButton("Exit");

        depositBtn.addActionListener(e -> {
            String input = JOptionPane.showInputDialog("Enter deposit amount:");
            if (input != null) {
                double amount = Double.parseDouble(input);
                account.deposit(amount);
            }
        });

        withdrawBtn.addActionListener(e -> {
            String input = JOptionPane.showInputDialog("Enter withdrawal amount:");
            if (input != null) {
                double amount = Double.parseDouble(input);
                account.withdraw(amount);
            }
        });

        balanceBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(null, "Current Balance: ₹" + account.getBalance());
        });

        infoBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(null,
                    "Account Holder: " + account.getAccountHolder() +
                    "\nBalance: ₹" + account.getBalance());
        });

        exitBtn.addActionListener(e -> System.exit(0));

        frame.add(depositBtn);
        frame.add(withdrawBtn);
        frame.add(balanceBtn);
        frame.add(infoBtn);
        frame.add(exitBtn);

        frame.setVisible(true);
    }
}
