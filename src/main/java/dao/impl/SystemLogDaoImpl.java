
package dao.impl;
import dao.SystemLogDao;
import model.SystemLog;
import java.util.*;
public class SystemLogDaoImpl implements SystemLogDao {
    private final List<SystemLog> store = new ArrayList<>();
    @Override public void add(SystemLog item) { store.add(item); }
    @Override public void update(SystemLog item) { delete(item.getId()); store.add(item); }
    @Override public void delete(int id) { store.removeIf(x -> x.getId() == id); }
    @Override public SystemLog findById(int id) { return store.stream().filter(x -> x.getId()==id).findFirst().orElse(null); }
    @Override public List<SystemLog> findAll() { return new ArrayList<>(store); }
}
