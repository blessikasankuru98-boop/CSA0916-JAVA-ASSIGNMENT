
import java.sql.*;
import java.util.Scanner;

public class LoginSecurity {

    static final String URL =
        "jdbc:mysql://localhost:3306/assignment5_db";

    static final String USER = "root";

    static final String PASSWORD =
        System.getenv("MYSQL_PASSWORD");

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // Unsafe login using Statement
    public static boolean unsafeLogin(
        String username, String password) {

        try {
            Connection con = connect();
            Statement st = con.createStatement();

            String query =
                "SELECT * FROM users WHERE username = '"
                + username + "' AND password = '"
                + password + "'";

            System.out.println("\nUnsafe SQL Query:");
            System.out.println(query);

            ResultSet rs = st.executeQuery(query);

            boolean success = rs.next();

            rs.close();
            st.close();
            con.close();

            return success;

        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    // Secure login using PreparedStatement
    public static boolean secureLogin(
        String username, String password) {

        String query =
            "SELECT * FROM users WHERE username = ? AND password = ?";

        try {
            Connection con = connect();
            PreparedStatement ps =
                con.prepareStatement(query);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            boolean success = rs.next();

            rs.close();
            ps.close();
            con.close();

            return success;

        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("LOGIN SECURITY TESTING");

        System.out.print("Enter username: ");
        String username = sc.nextLine();

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        System.out.println("\n--- LOGIN RESULTS ---");

        System.out.println("Unsafe Login: "
            + (unsafeLogin(username, password)
            ? "SUCCESS" : "FAILED"));

        System.out.println("Secure Login: "
            + (secureLogin(username, password)
            ? "SUCCESS" : "FAILED"));

        sc.close();
    }
}
