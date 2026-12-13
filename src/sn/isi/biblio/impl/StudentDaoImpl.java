
package sn.isi.biblio.impl;

import sn.isi.biblio.dao.StudentDao;
import sn.isi.biblio.model.Student;
import sn.isi.biblio.config.DbConfig;

import java.util.List;
import java.util.ArrayList;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentDaoImpl implements StudentDao {

    private DbConfig db = new DbConfig();
    private ResultSet rs;
    private int ok;

    @Override
    public List<Student> findAll() {
        List<Student> students = new ArrayList<>();

        try {
            db.initPrepar("SELECT * FROM student");
            rs = db.executeSelect();

            while (rs.next()) {
                Student s = new Student();

                s.setId(rs.getInt("id"));
                s.setStudentNumber(rs.getString("student_number"));
                s.setLastName(rs.getString("last_name"));
                s.setFirstName(rs.getString("first_name"));
                s.setEmail(rs.getString("email"));
                s.setProgram(rs.getString("program"));
                s.setLevel(rs.getString("level"));

                students.add(s);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.close();
        }

        return students;
    }

    @Override
    public int save(Student s) {
        try {
            db.initPrepar("INSERT INTO student (student_number, last_name, first_name, email, program, level) VALUES (?, ?, ?, ?, ?, ?)");

            db.getPstm().setString(1, s.getStudentNumber());
            db.getPstm().setString(2, s.getLastName());
            db.getPstm().setString(3, s.getFirstName());
            db.getPstm().setString(4, s.getEmail());
            db.getPstm().setString(5, s.getProgram());
            db.getPstm().setString(6, s.getLevel());

            ok = db.executeMAJ();

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.close();
        }

        return ok;
    }

    @Override
    public Student findById(int id) {
        Student s = null;

        try {
            db.initPrepar("SELECT * FROM student WHERE id = ?");
            db.getPstm().setInt(1, id);

            rs = db.executeSelect();

            if (rs.next()) {
                s = new Student();

                s.setId(rs.getInt("id"));
                s.setStudentNumber(rs.getString("student_number"));
                s.setLastName(rs.getString("last_name"));
                s.setFirstName(rs.getString("first_name"));
                s.setEmail(rs.getString("email"));
                s.setProgram(rs.getString("program"));
                s.setLevel(rs.getString("level"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.close();
        }

        return s;
    }

    @Override
    public int update(Student s) {
        try {
            db.initPrepar("UPDATE student SET student_number = ?, last_name = ?, first_name = ?, email = ?, program = ?, level = ? WHERE id = ?");

            db.getPstm().setString(1, s.getStudentNumber());
            db.getPstm().setString(2, s.getLastName());
            db.getPstm().setString(3, s.getFirstName());
            db.getPstm().setString(4, s.getEmail());
            db.getPstm().setString(5, s.getProgram());
            db.getPstm().setString(6, s.getLevel());
            db.getPstm().setInt(7, s.getId());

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
            db.initPrepar("DELETE FROM student WHERE id = ?");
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
