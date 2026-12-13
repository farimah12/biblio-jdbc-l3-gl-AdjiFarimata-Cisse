
package sn.isi.biblio.impl;

import sn.isi.biblio.dao.LoanDao;
import sn.isi.biblio.model.Loan;
import sn.isi.biblio.config.DbConfig;

import java.util.List;
import java.util.ArrayList;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public class LoanDaoImpl implements LoanDao {

    private DbConfig db = new DbConfig();
    private ResultSet rs;
    private int ok;

    @Override
    public List<Loan> findAll() {
        List<Loan> loans = new ArrayList<>();

        try {
            db.initPrepar("SELECT * FROM loan");
            rs = db.executeSelect();

            while (rs.next()) {
                Loan l = new Loan();

                l.setId(rs.getInt("id"));
                l.setStudentId(rs.getInt("student_id"));
                l.setBookId(rs.getInt("book_id"));
                l.setLoanDate(rs.getObject("loan_date", LocalDate.class));
                l.setDueDate(rs.getObject("due_date", LocalDate.class));
                l.setReturnDate(rs.getObject("return_date", LocalDate.class));
                l.setPenalty((Integer) rs.getObject("penalty"));

                loans.add(l);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.close();
        }

        return loans;
    }

    @Override
    public int save(Loan l) {
        try {
            db.initPrepar("INSERT INTO loan (student_id, book_id, loan_date, due_date, return_date, penalty) VALUES (?, ?, ?, ?, ?, ?)");

            db.getPstm().setInt(1, l.getStudentId());
            db.getPstm().setInt(2, l.getBookId());
            db.getPstm().setObject(3, l.getLoanDate());
            db.getPstm().setObject(4, l.getDueDate());
            db.getPstm().setObject(5, l.getReturnDate());
            db.getPstm().setObject(6, l.getPenalty());

            ok = db.executeMAJ();

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.close();
        }

        return ok;
    }

    @Override
    public Loan findById(int id) {
        Loan l = null;

        try {
            db.initPrepar("SELECT * FROM loan WHERE id = ?");
            db.getPstm().setInt(1, id);

            rs = db.executeSelect();

            if (rs.next()) {
                l = new Loan();

                l.setId(rs.getInt("id"));
                l.setStudentId(rs.getInt("student_id"));
                l.setBookId(rs.getInt("book_id"));
                l.setLoanDate(rs.getObject("loan_date", LocalDate.class));
                l.setDueDate(rs.getObject("due_date", LocalDate.class));
                l.setReturnDate(rs.getObject("return_date", LocalDate.class));
                l.setPenalty((Integer) rs.getObject("penalty"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.close();
        }

        return l;
    }

    @Override
    public int update(Loan l) {
        try {
            db.initPrepar("UPDATE loan SET student_id = ?, book_id = ?, loan_date = ?, due_date = ?, return_date = ?, penalty = ? WHERE id = ?");

            db.getPstm().setInt(1, l.getStudentId());
            db.getPstm().setInt(2, l.getBookId());
            db.getPstm().setObject(3, l.getLoanDate());
            db.getPstm().setObject(4, l.getDueDate());
            db.getPstm().setObject(5, l.getReturnDate());
            db.getPstm().setObject(6, l.getPenalty());
            db.getPstm().setInt(7, l.getId());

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
            db.initPrepar("DELETE FROM loan WHERE id = ?");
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
