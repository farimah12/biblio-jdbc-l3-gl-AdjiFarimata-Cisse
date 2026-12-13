
package sn.isi.biblio.impl;

import sn.isi.biblio.dao.BookDao;
import sn.isi.biblio.model.Book;
import sn.isi.biblio.config.DbConfig;

import java.util.List;
import java.util.ArrayList;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BookDaoImpl implements BookDao {

    private DbConfig db = new DbConfig();
    private ResultSet rs;
    private int ok;

    @Override
    public List<Book> findAll() {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT * FROM book";

        try {
            db.initPrepar(sql);
            rs = db.executeSelect();

            while (rs != null && rs.next()) {
                Book b = new Book();

                b.setId(rs.getInt("id"));
                b.setIsbn(rs.getString("isbn"));
                b.setTitle(rs.getString("title"));
                b.setPublicationYear((Integer) rs.getObject("publication_year"));
                b.setPublisher(rs.getString("publisher"));
                b.setPageCount(rs.getInt("page_count"));
                b.setTotalCopies(rs.getInt("total_copies"));
                b.setAvailableCopies(rs.getInt("available_copies"));
                b.setCategoryId(rs.getInt("category_id"));
                b.setAuthorId(rs.getInt("author_id"));

                books.add(b);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.close();
        }

        return books;
    }

    @Override
    public int save(Book b) {
        String sql = "INSERT INTO book (isbn, title, publication_year, publisher, page_count, total_copies, available_copies, category_id, author_id) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            db.initPrepar(sql);

            db.getPstm().setString(1, b.getIsbn());
            db.getPstm().setString(2, b.getTitle());
            db.getPstm().setObject(3, b.getPublicationYear());
            db.getPstm().setString(4, b.getPublisher());
            db.getPstm().setInt(5, b.getPageCount());
            db.getPstm().setInt(6, b.getTotalCopies());
            db.getPstm().setInt(7, b.getAvailableCopies());
            db.getPstm().setInt(8, b.getCategoryId());
            db.getPstm().setInt(9, b.getAuthorId());

            ok = db.getPstm().executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.close();
        }

        return ok;
    }

    @Override
    public Book findById(int id) {
        Book b = null;
        String sql = "SELECT * FROM book WHERE id = ?";

        try {
            db.initPrepar(sql);
            db.getPstm().setInt(1, id);

            rs = db.executeSelect();

            if (rs != null && rs.next()) {
                b = new Book();

                b.setId(rs.getInt("id"));
                b.setIsbn(rs.getString("isbn"));
                b.setTitle(rs.getString("title"));
                b.setPublicationYear((Integer) rs.getObject("publication_year"));
                b.setPublisher(rs.getString("publisher"));
                b.setPageCount(rs.getInt("page_count"));
                b.setTotalCopies(rs.getInt("total_copies"));
                b.setAvailableCopies(rs.getInt("available_copies"));
                b.setCategoryId(rs.getInt("category_id"));
                b.setAuthorId(rs.getInt("author_id"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.close();
        }

        return b;
    }

    @Override
    public int update(Book b) {
        String sql = "UPDATE book SET isbn = ?, title = ?, publication_year = ?, publisher = ?, page_count = ?, total_copies = ?, available_copies = ?, category_id = ?, author_id = ? WHERE id = ?";

        try {
            db.initPrepar(sql);

            db.getPstm().setString(1, b.getIsbn());
            db.getPstm().setString(2, b.getTitle());
            db.getPstm().setObject(3, b.getPublicationYear());
            db.getPstm().setString(4, b.getPublisher());
            db.getPstm().setInt(5, b.getPageCount());
            db.getPstm().setInt(6, b.getTotalCopies());
            db.getPstm().setInt(7, b.getAvailableCopies());
            db.getPstm().setInt(8, b.getCategoryId());
            db.getPstm().setInt(9, b.getAuthorId());
            db.getPstm().setInt(10, b.getId());

            ok = db.getPstm().executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.close();
        }

        return ok;
    }

    @Override
    public int delete(int id) {
        String sql = "DELETE FROM book WHERE id = ?";

        try {
            db.initPrepar(sql);
            db.getPstm().setInt(1, id);

            ok = db.getPstm().executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.close();
        }

        return ok;
    }
}
