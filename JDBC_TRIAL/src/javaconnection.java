import java.sql.*;

public class javaconnection {

    // Database details
    static final String URL = "jdbc:mysql://localhost:3306/bank";
    static final String USER = "root";
    static final String PASSWORD = "Harish@007";

    public static void main(String[] args) {

        try {

            // Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect Database
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            System.out.println("Database Connected Successfully\n");

            // CREATE TABLE
            String createTable = "CREATE TABLE IF NOT EXISTS students ("
                    + "id INT PRIMARY KEY, " + "name VARCHAR(50), " + "age INT)";

            Statement st = con.createStatement();
            st.execute(createTable);

            System.out.println("Table Created Successfully\n");

            // INSERT DATA
            String insertQuery = "INSERT INTO students(id, name, age) VALUES (?, ?, ?)";

            PreparedStatement psInsert = con.prepareStatement(insertQuery);

            psInsert.setInt(1, 3);
            psInsert.setString(2, "Selva");
            psInsert.setInt(3, 20);

            int insertRow = psInsert.executeUpdate();

            System.out.println(insertRow + " Row Inserted\n");

            // READ DATA
            String selectQuery = "SELECT * FROM students";

            ResultSet rs = st.executeQuery(selectQuery);

            System.out.println("Student Records:");
            System.out.println("-------------------------");

            while (rs.next()) {

                int id = rs.getInt("id");
                String name = rs.getString("name");
                int age = rs.getInt("age");

                System.out.println("ID   : " + id);
                System.out.println("Name : " + name);
                System.out.println("Age  : " + age);

                System.out.println("-------------------------");
            }

            // UPDATE DATA
            String updateQuery = "UPDATE students SET age = ? WHERE id = ?";

            PreparedStatement psUpdate = con.prepareStatement(updateQuery);

            psUpdate.setInt(2, 22);
            psUpdate.setInt(2, 1);

            int updateRow = psUpdate.executeUpdate();

            System.out.println(updateRow + " Row Updated\n");

            // DELETE DATA
//            String deleteQuery = "DELETE FROM students WHERE id = ?";
//
//            PreparedStatement psDelete = con.prepareStatement(deleteQuery);
//
//            psDelete.setInt(1, 1);
//
//            int deleteRow = psDelete.executeUpdate();
//
//            System.out.println(deleteRow + " Row Deleted\n");

            // Close Connection
            con.close();

            System.out.println("Connection Closed");

        } catch (Exception e) {

            System.out.println("Error: " + e);

        }
    }
}