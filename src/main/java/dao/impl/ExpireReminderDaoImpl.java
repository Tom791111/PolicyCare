
package dao.impl;
import dao.ExpireReminderDao;
import model.ExpireReminder;
import java.util.*;
public class ExpireReminderDaoImpl implements ExpireReminderDao {
    private final List<ExpireReminder> store = new ArrayList<>();
    @Override public void add(ExpireReminder item) { store.add(item); }
    @Override public void update(ExpireReminder item) { delete(item.getId()); store.add(item); }
    @Override public void delete(int id) { store.removeIf(x -> x.getId() == id); }
    @Override public ExpireReminder findById(int id) { return store.stream().filter(x -> x.getId()==id).findFirst().orElse(null); }
    @Override public List<ExpireReminder> findAll() { return new ArrayList<>(store); }
}
