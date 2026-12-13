
package sn.isi.biblio.service;

import sn.isi.biblio.dao.AuthorDao;
import sn.isi.biblio.impl.AuthorDaoImpl;
import sn.isi.biblio.model.Author;

import java.util.List;

public class AuthorService {

    private AuthorDao dao = new AuthorDaoImpl();

    public List<Author> findAll() {
        return dao.findAll();
    }

    public int save(Author a) {
        return dao.save(a);
    }

    public Author findById(int id) {
        return dao.findById(id);
    }

    public int update(Author a) {
        return dao.update(a);
    }

    public int delete(int id) {
        return dao.delete(id);
    }
}
