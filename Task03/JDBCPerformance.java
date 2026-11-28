
import java.sql.*;

public class JDBCPerformance {

    static final String URL =
        "jdbc:mysql://localhost:3306/assignment5_db";

    static final String USER = "root";

    static final String PASSWORD =
        System.getenv("MYSQL_PASSWORD");

    static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    static void clearTable(Connection con) throws SQLException {
        Statement st = con.createStatement();
        st.executeUpdate("DELETE FROM bus_passes");
        st.close();
    }

    // 1. Statement insertion
    static long statementInsert(int count) throws Exception {

        Connection con = connect();
        clearTable(con);

        Statement st = con.createStatement();

        long start = System.currentTimeMillis();

        for (int i = 1; i <= count; i++) {
            String sql = "INSERT INTO bus_passes VALUES ("
                + i + ", 'Student" + i
                + "', 'Chennai-Madurai', 500)";

            st.executeUpdate(sql);
        }

        long time = System.currentTimeMillis() - start;

        st.close();
        con.close();

        return time;
    }

    // 2. PreparedStatement with auto-commit
    static long preparedAutoCommit(int count) throws Exception {

        Connection con = connect();
        clearTable(con);

        con.setAutoCommit(true);

        String sql =
            "INSERT INTO bus_passes VALUES (?, ?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(sql);

        long start = System.currentTimeMillis();

        for (int i = 1; i <= count; i++) {
            ps.setInt(1, i);
            ps.setString(2, "Student" + i);
            ps.setString(3, "Chennai-Madurai");
            ps.setDouble(4, 500);

            ps.executeUpdate();
        }

        long time = System.currentTimeMillis() - start;

        ps.close();
        con.close();

        return time;
    }

    // 3. PreparedStatement with transaction
    static long preparedTransaction(int count) throws Exception {

        Connection con = connect();
        clearTable(con);

        con.setAutoCommit(false);

        String sql =
            "INSERT INTO bus_passes VALUES (?, ?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(sql);

        long start = System.currentTimeMillis();

        try {
            for (int i = 1; i <= count; i++) {
                ps.setInt(1, i);
                ps.setString(2, "Student" + i);
                ps.setString(3, "Chennai-Madurai");
                ps.setDouble(4, 500);

                ps.executeUpdate();
            }

            con.commit();

        } catch (Exception e) {
            con.rollback();
            throw e;
        }

        long time = System.currentTimeMillis() - start;

        ps.close();
        con.close();

        return time;
    }

    // 4. PreparedStatement batch insertion
    static long preparedBatch(int count) throws Exception {

        Connection con = connect();
        clearTable(con);

        con.setAutoCommit(false);

        String sql =
            "INSERT INTO bus_passes VALUES (?, ?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(sql);

        long start = System.currentTimeMillis();

        try {
            for (int i = 1; i <= count; i++) {
                ps.setInt(1, i);
                ps.setString(2, "Student" + i);
                ps.setString(3, "Chennai-Madurai");
                ps.setDouble(4, 500);

                ps.addBatch();

                if (i % 500 == 0) {
                    ps.executeBatch();
                    ps.clearBatch();
                }
            }

            ps.executeBatch();
            con.commit();

        } catch (Exception e) {
            con.rollback();
            throw e;
        }

        long time = System.currentTimeMillis() - start;

        ps.close();
        con.close();

        return time;
    }

    // Transaction rollback testing
    static void rollbackTest() throws Exception {

        Connection con = connect();

        clearTable(con);

        Statement st = con.createStatement();

        st.executeUpdate(
            "INSERT INTO bus_passes VALUES " +
            "(1, 'Student1', 'Chennai', 500), " +
            "(2, 'Student2', 'Madurai', 600)"
        );

        con.setAutoCommit(false);

        try {
            st.executeUpdate(
                "INSERT INTO bus_passes VALUES " +
                "(3, 'Student3', 'Chennai', 500)"
            );

            // Duplicate primary key: pass_id 1
            st.executeUpdate(
                "INSERT INTO bus_passes VALUES " +
                "(1, 'Duplicate', 'Chennai', 500)"
            );

            con.commit();

        } catch (SQLException e) {
            con.rollback();

            System.out.println(
                "Duplicate entry error occurred."
            );

            System.out.println(
                "Transaction rolled back."
            );
        }

        st.close();

        ResultSet rs = con.createStatement().executeQuery(
            "SELECT COUNT(*) FROM bus_passes"
        );

        if (rs.next()) {
            System.out.println(
                "Records remaining after rollback: "
                + rs.getInt(1)
            );
        }

        rs.close();
        con.close();
    }

    public static void main(String[] args) {

        int[] sizes = {1000, 10000, 100000};

        try {
            System.out.println("JDBC PERFORMANCE COMPARISON");

            for (int size : sizes) {

                System.out.println("\n-------------------------");
                System.out.println("Records: " + size);

                System.out.println(
                    "Statement: " +
                    statementInsert(size) + " ms"
                );

                System.out.println(
                    "PreparedStatement Auto-commit: " +
                    preparedAutoCommit(size) + " ms"
                );

                System.out.println(
                    "PreparedStatement Transaction: " +
                    preparedTransaction(size) + " ms"
                );

                System.out.println(
                    "PreparedStatement Batch: " +
                    preparedBatch(size) + " ms"
                );
            }

            System.out.println("\nROLLBACK TEST");

            rollbackTest();

        } catch (Exception e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }
}
