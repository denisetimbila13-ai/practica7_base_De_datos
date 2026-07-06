package connBbdd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class connOpen implements parametrizable {

    private Connection conn = null;
    private ResultSet res = null;

    public Connection open() throws SQLException {

        try {

            Class.forName(drive);

            conn = DriverManager.getConnection(getURL());

            if (conn != null) {
                System.out.println("Conexion Establecida!!");
            }

        } catch (ClassNotFoundException e) {

            System.err.println("Error en la conexion" + e);

        }

        return conn;

    }

    public boolean close() throws SQLException {

        if (conn != null) {

            conn.close();
            return true;

        }

        return false;

    }

    public boolean updateQuery(String sql) throws SQLException {

        PreparedStatement pstmt = open().prepareStatement(sql);

        pstmt.executeUpdate();

        pstmt.close();

        return close();

    }

    public ResultSet query(String sql) throws SQLException {

        PreparedStatement pstmt = open().prepareStatement(sql);

        res = pstmt.executeQuery();

        return res;

    }

}
