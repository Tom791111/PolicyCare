
package dao;
import java.util.*;
import model.Report;
public interface ReportDao {
    void add(Report item);
    void update(Report item);
    void delete(int id);
    Report findById(int id);
    List<Report> findAll();
}
