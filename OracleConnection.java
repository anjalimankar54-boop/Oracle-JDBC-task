import java.sql.Connection;
import java.sql.DriverManager;

public class OracleConnection {

    public static void main(String[] args) {

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");

            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:XE",
                    "system",
                    "oracle"
            );

            System.out.println("Connection Successful");
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}