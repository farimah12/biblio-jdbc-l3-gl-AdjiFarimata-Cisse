
package sn.isi.biblio.dao;

import sn.isi.biblio.model.Author;
import java.util.List;

public interface AuthorDao {

    List<Author> findAll();

    int save(Author a);

    Author findById(int id);

    int update(Author a);

    int delete(int id);
}
