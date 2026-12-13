
package sn.isi.biblio.impl;

import sn.isi.biblio.dao.CategoryDao;
import sn.isi.biblio.model.Category;
import sn.isi.biblio.config.DbConfig;

import java.util.List;
import java.util.ArrayList;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CategoryDaoImpl implements CategoryDao {

    private DbConfig db = new DbConfig();
    private ResultSet rs;
    private int ok;

    @Override
    public List<Category> findAll() {
        List<Category> categories = new ArrayList<>();
        String sql = "SELECT id, label FROM category";

        try {
            db.initPrepar(sql);
            rs = db.executeSelect();

            while (rs != null && rs.next()) {
                Category c = new Category();
                c.setId(rs.getInt("id"));
                c.setLabel(rs.getString("label"));

                categories.add(c);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.close();
        }

        return categories;
    }

    @Override
    public int save(Category c) {
        String sql = "INSERT INTO category (label) VALUES (?)";

        try {
            db.initPrepar(sql);
            db.getPstm().setString(1, c.getLabel());

            ok = db.getPstm().executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.close();
        }

        return ok;
    }

    @Override
    public Category findById(int id) {
        Category c = null;
        String sql = "SELECT id, label FROM category WHERE id = ?";

        try {
            db.initPrepar(sql);
            db.getPstm().setInt(1, id);

            rs = db.executeSelect();

            if (rs != null && rs.next()) {
                c = new Category();
                c.setId(rs.getInt("id"));
                c.setLabel(rs.getString("label"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.close();
        }

        return c;
    }

    @Override
    public int update(Category c) {
        String sql = "UPDATE category SET label = ? WHERE id = ?";

        try {
            db.initPrepar(sql);
            db.getPstm().setString(1, c.getLabel());
            db.getPstm().setInt(2, c.getId());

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
        String sql = "DELETE FROM category WHERE id = ?";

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
