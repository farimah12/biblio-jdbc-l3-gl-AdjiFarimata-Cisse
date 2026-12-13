
package sn.isi.biblio.service;

import sn.isi.biblio.dao.CategoryDao;
import sn.isi.biblio.impl.CategoryDaoImpl;
import sn.isi.biblio.model.Category;

import java.util.List;

public class CategoryService {

    private CategoryDao dao = new CategoryDaoImpl();

    public List<Category> findAll() {
        return dao.findAll();
    }

    public int save(Category c) {
        return dao.save(c);
    }

    public Category findById(int id) {
        return dao.findById(id);
    }

    public int update(Category c) {
        return dao.update(c);
    }

    public int delete(int id) {
        return dao.delete(id);
    }
}
