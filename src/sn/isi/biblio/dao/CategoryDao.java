package sn.isi.biblio.dao;
import sn.isi.biblio.model.Category;
import java.util.List;
public interface CategoryDao {
    List<Category> findAll();
    int save(Category c);
    Category findById(int id);
    int update(Category c);
    int delete(int id);

}
