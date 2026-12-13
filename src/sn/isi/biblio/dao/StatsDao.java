package sn.isi.biblio.dao;
import java.util.List;
import java.util.Map;
public interface StatsDao {
    List<Map<String, Object>> topBorrowedBooks(int limit);
    List<Map<String, Object>> loansByCategory();
    List<Map<String, Object>> topStudents(int limit);
    double occupancyRate();
}
