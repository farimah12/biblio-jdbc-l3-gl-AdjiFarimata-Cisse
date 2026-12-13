
package sn.isi.biblio.impl;

import sn.isi.biblio.dao.StatsDao;
import sn.isi.biblio.config.DbConfig;

import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.HashMap;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StatsDaoImpl implements StatsDao {

    private DbConfig db = new DbConfig();

    @Override
    public List<Map<String, Object>> topBorrowedBooks(int limit) {
        List<Map<String, Object>> books = new ArrayList<>();

        String sql = "SELECT b.title AS label, COUNT(*) AS total " +
                "FROM book b " +
                "JOIN loan l ON b.id = l.book_id " +
                "GROUP BY b.id, b.title " +
                "ORDER BY total DESC, b.title ASC " +
                "LIMIT ?";

        try {
            db.initPrepar(sql);
            db.getPstm().setInt(1, limit);

            ResultSet rs = db.executeSelect();

            while (rs != null && rs.next()) {
                Map<String, Object> row = new HashMap<>();

                row.put("label", rs.getString("label"));
                row.put("total", rs.getInt("total"));

                books.add(row);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.close();
        }

        return books;
    }

    @Override
    public List<Map<String, Object>> loansByCategory() {
        List<Map<String, Object>> categories = new ArrayList<>();

        String sql = "SELECT c.label AS label, COUNT(l.id) AS total " +
                "FROM category c " +
                "LEFT JOIN book b ON c.id = b.category_id " +
                "LEFT JOIN loan l ON b.id = l.book_id " +
                "GROUP BY c.id, c.label " +
                "ORDER BY total DESC, c.label ASC";

        try {
            db.initPrepar(sql);

            ResultSet rs = db.executeSelect();

            while (rs != null && rs.next()) {
                Map<String, Object> row = new HashMap<>();

                row.put("label", rs.getString("label"));
                row.put("total", rs.getInt("total"));

                categories.add(row);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.close();
        }

        return categories;
    }

    @Override
    public List<Map<String, Object>> topStudents(int limit) {
        List<Map<String, Object>> students = new ArrayList<>();

        String sql = "SELECT CONCAT(s.first_name, ' ', s.last_name) AS label, COUNT(*) AS total " +
                "FROM student s " +
                "JOIN loan l ON s.id = l.student_id " +
                "GROUP BY s.id, s.first_name, s.last_name " +
                "ORDER BY total DESC, s.last_name ASC " +
                "LIMIT ?";

        try {
            db.initPrepar(sql);
            db.getPstm().setInt(1, limit);

            ResultSet rs = db.executeSelect();

            while (rs != null && rs.next()) {
                Map<String, Object> row = new HashMap<>();

                row.put("label", rs.getString("label"));
                row.put("total", rs.getInt("total"));

                students.add(row);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.close();
        }

        return students;
    }

    @Override
    public double occupancyRate() {
        String sql = "SELECT COALESCE(" +
                "SUM(total_copies - available_copies) * 100.0 " +
                "/ NULLIF(SUM(total_copies), 0), " +
                "0) AS rate " +
                "FROM book";

        try {
            db.initPrepar(sql);

            ResultSet rs = db.executeSelect();

            if (rs != null && rs.next()) {
                return rs.getDouble("rate");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.close();
        }

        return 0;
    }
}
