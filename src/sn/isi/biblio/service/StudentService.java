
package sn.isi.biblio.service;

import sn.isi.biblio.dao.StudentDao;
import sn.isi.biblio.impl.StudentDaoImpl;
import sn.isi.biblio.model.Student;

import java.util.List;

public class StudentService {

    private StudentDao dao = new StudentDaoImpl();

    public List<Student> findAll() {
        return dao.findAll();
    }

    public int save(Student s) {
        return dao.save(s);
    }

    public Student findById(int id) {
        return dao.findById(id);
    }

    public int update(Student s) {
        return dao.update(s);
    }

    public int delete(int id) {
        return dao.delete(id);
    }
}
