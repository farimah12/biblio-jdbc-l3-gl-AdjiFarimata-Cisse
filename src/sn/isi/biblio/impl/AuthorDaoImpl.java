
package sn.isi.biblio.impl;

import sn.isi.biblio.dao.AuthorDao;
import sn.isi.biblio.model.Author;
import sn.isi.biblio.config.DbConfig;

import java.util.List;
import java.util.ArrayList;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AuthorDaoImpl implements AuthorDao {

    private DbConfig db = new DbConfig();
    private ResultSet rs;
    private int ok;

    @Override
    public List<Author> findAll() {
        List<Author> authors = new ArrayList<>();

        try {
            db.initPrepar("SELECT * FROM author");
            rs = db.executeSelect();

            while (rs.next()) {
                Author a = new Author();
                a.setId(rs.getInt("id"));
                a.setLastName(rs.getString("last_name"));
                a.setFirstName(rs.getString("first_name"));
                a.setNationality(rs.getString("nationality"));

                authors.add(a);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.close();
        }

        return authors;
    }

    @Override
    public int save(Author a) {
        try {
            db.initPrepar("INSERT INTO author (last_name, first_name, nationality) VALUES (?, ?, ?)");

            db.getPstm().setString(1, a.getLastName());
            db.getPstm().setString(2, a.getFirstName());
            db.getPstm().setString(3, a.getNationality());

            ok = db.executeMAJ();

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.close();
        }

        return ok;
    }

    @Override
    public Author findById(int id) {
        Author a = null;

        try {
            db.initPrepar("SELECT * FROM author WHERE id = ?");
            db.getPstm().setInt(1, id);

            rs = db.executeSelect();

            if (rs.next()) {
                a = new Author();
                a.setId(rs.getInt("id"));
                a.setLastName(rs.getString("last_name"));
                a.setFirstName(rs.getString("first_name"));
                a.setNationality(rs.getString("nationality"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.close();
        }

        return a;
    }

    @Override
    public int update(Author a) {
        try {
            db.initPrepar("UPDATE author SET last_name = ?, first_name = ?, nationality = ? WHERE id = ?");

            db.getPstm().setString(1, a.getLastName());
            db.getPstm().setString(2, a.getFirstName());
            db.getPstm().setString(3, a.getNationality());
            db.getPstm().setInt(4, a.getId());

            ok = db.executeMAJ();

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.close();
        }

        return ok;
    }

    @Override
    public int delete(int id) {
        try {
            db.initPrepar("DELETE FROM author WHERE id = ?");
            db.getPstm().setInt(1, id);

            ok = db.executeMAJ();

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.close();
        }

        return ok;
    }
}
