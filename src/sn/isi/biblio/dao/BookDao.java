
package sn.isi.biblio.dao;

import sn.isi.biblio.model.Book;
import java.util.List;

public interface BookDao {

    List<Book> findAll();

    int save(Book b);

    Book findById(int id);

    int update(Book b);

    int delete(int id);
}
