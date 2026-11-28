
import javax.swing.*;
import java.awt.*;
import java.util.*;

public class HospitalAppointment extends JFrame {

    JTextField nameField, idField, dateField;
    JComboBox<String> departmentBox, doctorBox;
    JLabel statusLabel;

    Map<String, String[]> doctors = new HashMap<>();

    public HospitalAppointment() {

        setTitle("Hospital Appointment Booking");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        doctors.put("Cardiology",
                new String[]{"Dr. Kumar", "Dr. Priya"});

        doctors.put("Neurology",
                new String[]{"Dr. Arun", "Dr. Meena"});

        doctors.put("Orthopedics",
                new String[]{"Dr. Ravi", "Dr. Divya"});

        doctors.put("Dermatology",
                new String[]{"Dr. Suresh", "Dr. Anitha"});

        JPanel panel = new JPanel(new GridLayout(7, 2, 10, 10));

        panel.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(new JLabel("Patient Name:"));
        nameField = new JTextField();
        panel.add(nameField);

        panel.add(new JLabel("Patient ID:"));
        idField = new JTextField();
        panel.add(idField);

        panel.add(new JLabel("Department:"));

        departmentBox = new JComboBox<>(
                new String[]{"Cardiology", "Neurology",
                        "Orthopedics", "Dermatology"});

        panel.add(departmentBox);

        panel.add(new JLabel("Select Doctor:"));
        doctorBox = new JComboBox<>();
        panel.add(doctorBox);

        panel.add(new JLabel("Appointment Date:"));
        dateField = new JTextField("DD-MM-YYYY");
        panel.add(dateField);

        JButton bookButton = new JButton("Book Appointment");
        JButton clearButton = new JButton("Clear");

        panel.add(bookButton);
        panel.add(clearButton);

        statusLabel = new JLabel("Enter patient details.");
        panel.add(statusLabel);

        add(panel);

        departmentBox.addActionListener(e -> {
            String department =
                    (String) departmentBox.getSelectedItem();

            doctorBox.removeAllItems();

            for (String doctor : doctors.get(department)) {
                doctorBox.addItem(doctor);
            }
        });

        departmentBox.setSelectedIndex(0);

        bookButton.addActionListener(e -> {

            String name = nameField.getText().trim();
            String id = idField.getText().trim();
            String date = dateField.getText().trim();

            if (name.isEmpty() || id.isEmpty()
                    || date.isEmpty()
                    || date.equals("DD-MM-YYYY")) {

                JOptionPane.showMessageDialog(this,
                        "Please enter all patient details.");

                return;
            }

            String department =
                    (String) departmentBox.getSelectedItem();

            String doctor =
                    (String) doctorBox.getSelectedItem();

            String message =
                    "Appointment Booked Successfully!\n"
                    + "Patient Name: " + name + "\n"
                    + "Patient ID: " + id + "\n"
                    + "Department: " + department + "\n"
                    + "Doctor: " + doctor + "\n"
                    + "Date: " + date;

            statusLabel.setText("Appointment Booked");

            JOptionPane.showMessageDialog(this, message);
        });

        clearButton.addActionListener(e -> {
            nameField.setText("");
            idField.setText("");
            dateField.setText("");
            statusLabel.setText("Enter patient details.");
            departmentBox.setSelectedIndex(0);
        });
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new HospitalAppointment().setVisible(true);
        });
    }
}
