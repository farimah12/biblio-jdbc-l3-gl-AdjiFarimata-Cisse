
package sn.isi.biblio.dao;

import sn.isi.biblio.model.Loan;
import java.util.List;

public interface LoanDao {

    List<Loan> findAll();

    int save(Loan l);

    Loan findById(int id);

    int update(Loan l);

    int delete(int id);
}
