
package sn.isi.biblio.config;

import java.sql.*;

public class DbConfig {

    private Connection cnx;
    private PreparedStatement pstm;
    private ResultSet rs;
    private int ok;

    private static final String URL =
            "jdbc:postgresql://localhost:5432/BiblioJDBCL3_db";

    private static final String USER = "postgres";

    private static final String PASSWORD =
            System.getenv("BIBLIO_DB_PASSWORD");

    private void connect() throws SQLException {
        if (PASSWORD == null || PASSWORD.isEmpty()) {
            throw new SQLException("Database password not configured.");
        }

        cnx = DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public void initPrepar(String sql) {
        try {
            connect();
            pstm = cnx.prepareStatement(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public ResultSet executeSelect() {
        rs = null;
        try {
            rs = pstm.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rs;
    }

    public int executeMAJ() {
        ok = 0;
        try {
            ok = pstm.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ok;
    }

    public void close() {
        try {
            if (rs != null) rs.close();
            if (pstm != null) pstm.close();
            if (cnx != null) cnx.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public PreparedStatement getPstm() {
        return pstm;
    }
}
