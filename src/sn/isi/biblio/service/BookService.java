
package sn.isi.biblio.service;

import sn.isi.biblio.dao.BookDao;
import sn.isi.biblio.impl.BookDaoImpl;
import sn.isi.biblio.model.Book;

import java.util.List;

public class BookService {

    private BookDao dao = new BookDaoImpl();

    public List<Book> findAll() {
        return dao.findAll();
    }

    public int save(Book b) {
        return dao.save(b);
    }

    public Book findById(int id) {
        return dao.findById(id);
    }

    public int update(Book b) {
        return dao.update(b);
    }

    public int delete(int id) {
        return dao.delete(id);
    }
}
