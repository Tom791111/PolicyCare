
package dao.impl;
import dao.ReportDao;
import model.Report;
import java.util.*;
public class ReportDaoImpl implements ReportDao {
    private final List<Report> store = new ArrayList<>();
    @Override public void add(Report item) { store.add(item); }
    @Override public void update(Report item) { delete(item.getId()); store.add(item); }
    @Override public void delete(int id) { store.removeIf(x -> x.getId() == id); }
    @Override public Report findById(int id) { return store.stream().filter(x -> x.getId()==id).findFirst().orElse(null); }
    @Override public List<Report> findAll() { return new ArrayList<>(store); }
}
