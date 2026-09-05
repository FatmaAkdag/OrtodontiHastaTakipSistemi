package ortodonti.hasta.takip.sistemi;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {

        try {

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/ortodonti_db",
                    "root",
                    ""
            );

            return con;

        } catch (Exception e) {

            System.out.println("Bağlantı Hatası: " + e);

            return null;
        }
    }

    static com.sun.jdi.connect.spi.Connection baglantiAl() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
