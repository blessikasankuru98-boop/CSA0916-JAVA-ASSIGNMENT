
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Converter3 extends JFrame {

    JTextField amount;
    JComboBox<String> from, to;
    JLabel result;

    public Converter3() {
        setTitle("Converter - Anonymous Inner Class");
        setSize(400, 250);
        setLayout(new GridLayout(5, 2, 10, 10));
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        add(new JLabel("Amount:"));
        amount = new JTextField();
        add(amount);

        add(new JLabel("From:"));
        from = new JComboBox<>(new String[]{"INR", "USD", "EUR"});
        add(from);

        add(new JLabel("To:"));
        to = new JComboBox<>(new String[]{"INR", "USD", "EUR"});
        add(to);

        JButton button = new JButton("Convert");
        add(button);

        result = new JLabel("Result");
        add(result);

        ActionListener handler = new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    double value = Double.parseDouble(amount.getText().trim());

                    if (value <= 0) {
                        JOptionPane.showMessageDialog(Converter3.this,
                                "Enter a positive amount.");
                        return;
                    }

                    String f = from.getSelectedItem().toString();
                    String t = to.getSelectedItem().toString();

                    double inr = value;
                    if (f.equals("USD")) inr = value * 84;
                    if (f.equals("EUR")) inr = value * 90;

                    double answer = inr;
                    if (t.equals("USD")) answer = inr / 84;
                    if (t.equals("EUR")) answer = inr / 90;

                    String message = String.format(
                            "%.2f %s = %.2f %s", value, f, answer, t);

                    result.setText(message);
                    JOptionPane.showMessageDialog(Converter3.this, message);

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(Converter3.this,
                            "Please enter a valid amount.");
                }
            }
        };

        button.addActionListener(handler);
        amount.addActionListener(handler);

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Converter3());
    }
}
