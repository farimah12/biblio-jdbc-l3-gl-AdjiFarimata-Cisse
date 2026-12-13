
package sn.isi.biblio.dao;

import sn.isi.biblio.model.Student;
import java.util.List;

public interface StudentDao {

    List<Student> findAll();

    int save(Student s);

    Student findById(int id);

    int update(Student s);

    int delete(int id);
}
