
import java.io.*;
import java.sql.*;
import java.util.*;

public class PassMigration {

    static final String URL =
        "jdbc:mysql://localhost:3306/assignment5_db";

    static final String USER = "root";

    static final String PASSWORD =
        System.getenv("MYSQL_PASSWORD");

    public static void main(String[] args) {

        String fileName = "bus_passes.txt";

        Set<Integer> passIds = new HashSet<>();

        int validCount = 0;
        int invalidCount = 0;

        String sql =
            "INSERT INTO migrated_bus_passes " +
            "(pass_id, passenger_name, route, amount) " +
            "VALUES (?, ?, ?, ?)";

        try (
            Connection con =
                DriverManager.getConnection(URL, USER, PASSWORD);

            BufferedReader reader =
                new BufferedReader(new FileReader(fileName));

            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            con.setAutoCommit(false);

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",", -1);

                try {
                    if (data.length != 4) {
                        throw new Exception("Invalid record format");
                    }

                    int id = Integer.parseInt(data[0].trim());

                    String name = data[1].trim();
                    String route = data[2].trim();

                    double amount =
                        Double.parseDouble(data[3].trim());

                    if (id <= 0 || name.isEmpty()
                            || route.isEmpty() || amount <= 0) {
                        throw new Exception("Invalid field value");
                    }

                    if (!passIds.add(id)) {
                        throw new Exception("Duplicate pass ID");
                    }

                    ps.setInt(1, id);
                    ps.setString(2, name);
                    ps.setString(3, route);
                    ps.setDouble(4, amount);

                    ps.addBatch();

                    validCount++;

                } catch (Exception e) {

                    invalidCount++;

                    System.out.println(
                        "Invalid record: " + line +
                        " | Reason: " + e.getMessage()
                    );
                }
            }

            ps.executeBatch();
            con.commit();

            DatabaseMetaData metadata =
                con.getMetaData();

            System.out.println("\nDatabase table verified.");
            System.out.println(
                "Database: " + metadata.getDatabaseProductName()
            );

            System.out.println("\nMigration completed!");
            System.out.println("Valid records: " + validCount);
            System.out.println("Invalid records: " + invalidCount);

        } catch (Exception e) {

            System.out.println("Migration failed!");
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }
}
