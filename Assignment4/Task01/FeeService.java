
public class FeeService {

    public String processPayment(String name, String regNo, double amount) {

        if (name.isEmpty() || regNo.isEmpty()) {
            return "Please enter all student details.";
        }

        if (amount <= 0) {
            return "Enter a valid fee amount.";
        }

        return "Payment Successful!\n"
                + "Student Name: " + name
                + "\nRegister Number: " + regNo
                + "\nAmount Paid: Rs. " + amount;
    }
}
