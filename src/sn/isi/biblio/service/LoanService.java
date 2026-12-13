
package sn.isi.biblio.service;

import sn.isi.biblio.dao.LoanDao;
import sn.isi.biblio.impl.LoanDaoImpl;
import sn.isi.biblio.model.Loan;

import java.util.List;

public class LoanService {

    private LoanDao dao = new LoanDaoImpl();

    public List<Loan> findAll() {
        return dao.findAll();
    }

    public int save(Loan l) {
        return dao.save(l);
    }

    public Loan findById(int id) {
        return dao.findById(id);
    }

    public int update(Loan l) {
        return dao.update(l);
    }

    public int delete(int id) {
        return dao.delete(id);
    }
}
