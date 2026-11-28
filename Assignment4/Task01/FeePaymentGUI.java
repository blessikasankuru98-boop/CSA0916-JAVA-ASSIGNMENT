
import javax.swing.*;
import java.awt.*;

public class FeePaymentGUI extends JFrame {

    JTextField nameField, regField, amountField;
    JLabel statusLabel;
    String receipt = "";

    FeeService service = new FeeService();

    public FeePaymentGUI() {

        setTitle("Student Fee Payment System");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(new JLabel("Student Name:"));
        nameField = new JTextField();
        panel.add(nameField);

        panel.add(new JLabel("Register Number:"));
        regField = new JTextField();
        panel.add(regField);

        panel.add(new JLabel("Fee Amount:"));
        amountField = new JTextField();
        panel.add(amountField);

        JButton payButton = new JButton("Pay Fee");
        JButton receiptButton = new JButton("Generate Receipt");

        panel.add(payButton);
        panel.add(receiptButton);

        statusLabel = new JLabel("Enter student details.");
        panel.add(statusLabel);

        JButton clearButton = new JButton("Clear");
        panel.add(clearButton);

        add(panel);

        payButton.addActionListener(e -> {

            try {
                String name = nameField.getText().trim();
                String regNo = regField.getText().trim();
                double amount = Double.parseDouble(amountField.getText());

                receipt = service.processPayment(name, regNo, amount);

                statusLabel.setText("Payment Successful");

                if (receipt.startsWith("Payment Successful")) {
                    JOptionPane.showMessageDialog(this, receipt);
                } else {
                    JOptionPane.showMessageDialog(this, receipt);
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Please enter a valid amount.");
            }
        });

        receiptButton.addActionListener(e -> {

            if (receipt.startsWith("Payment Successful")) {
                JOptionPane.showMessageDialog(this, receipt);
            } else {
                JOptionPane.showMessageDialog(this,
                        "Please complete payment first.");
            }
        });

        clearButton.addActionListener(e -> {
            nameField.setText("");
            regField.setText("");
            amountField.setText("");
            statusLabel.setText("Enter student details.");
            receipt = "";
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new FeePaymentGUI().setVisible(true);
        });
    }
}
