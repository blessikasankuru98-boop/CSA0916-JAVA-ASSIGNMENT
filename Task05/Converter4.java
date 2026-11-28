
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Converter4 extends JFrame {

    JTextField amountField;
    JComboBox<String> fromBox, toBox;
    JLabel resultLabel;

    public Converter4() {

        setTitle("Currency Converter - Lambda Expression");
        setSize(450, 300);
        setLayout(new GridLayout(5, 2, 10, 10));
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        add(new JLabel("Enter Amount:"));
        amountField = new JTextField();
        add(amountField);

        add(new JLabel("From Currency:"));
        fromBox = new JComboBox<>(
                new String[]{"INR", "USD", "EUR"});
        add(fromBox);

        add(new JLabel("To Currency:"));
        toBox = new JComboBox<>(
                new String[]{"INR", "USD", "EUR"});
        add(toBox);

        JButton convertButton = new JButton("Convert");
        add(convertButton);

        resultLabel = new JLabel("Conversion Result");
        add(resultLabel);

        convertButton.addActionListener(e -> convert());

        amountField.addActionListener(e -> convert());

        setVisible(true);
    }

    void convert() {

        try {

            double amount = Double.parseDouble(
                    amountField.getText().trim());

            if (amount <= 0) {
                JOptionPane.showMessageDialog(this,
                        "Enter a positive amount.");
                return;
            }

            String from = fromBox.getSelectedItem().toString();
            String to = toBox.getSelectedItem().toString();

            double inINR;

            switch (from) {
                case "USD":
                    inINR = amount * 84;
                    break;
                case "EUR":
                    inINR = amount * 90;
                    break;
                default:
                    inINR = amount;
            }

            double result;

            switch (to) {
                case "USD":
                    result = inINR / 84;
                    break;
                case "EUR":
                    result = inINR / 90;
                    break;
                default:
                    result = inINR;
            }

            String message = String.format(
                    "%.2f %s = %.2f %s",
                    amount, from, result, to);

            resultLabel.setText(message);

            JOptionPane.showMessageDialog(this, message);

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,
                    "Please enter a valid amount.");
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new Converter4();
        });
    }
}
