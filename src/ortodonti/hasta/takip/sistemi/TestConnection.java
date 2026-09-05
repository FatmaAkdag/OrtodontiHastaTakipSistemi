package ortodonti.hasta.takip.sistemi;

import java.sql.Connection;

public class TestConnection {

    public static void main(String[] args) {

        Connection con = DBConnection.getConnection();

        if (con != null) {

            System.out.println("Veritabanına bağlanıldı.");

        } else {

            System.out.println("Bağlantı başarısız.");

        }
    }
}
