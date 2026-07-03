
package dao.impl;
import dao.DashboardDao;
import model.Dashboard;
import java.util.*;
public class DashboardDaoImpl implements DashboardDao {
    private final List<Dashboard> store = new ArrayList<>();
    @Override public void add(Dashboard item) { store.add(item); }
    @Override public void update(Dashboard item) { delete(item.getId()); store.add(item); }
    @Override public void delete(int id) { store.removeIf(x -> x.getId() == id); }
    @Override public Dashboard findById(int id) { return store.stream().filter(x -> x.getId()==id).findFirst().orElse(null); }
    @Override public List<Dashboard> findAll() { return new ArrayList<>(store); }
}
