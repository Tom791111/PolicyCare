
package dao.impl;
import dao.NotificationDao;
import model.Notification;
import java.util.*;
public class NotificationDaoImpl implements NotificationDao {
    private final List<Notification> store = new ArrayList<>();
    @Override public void add(Notification item) { store.add(item); }
    @Override public void update(Notification item) { delete(item.getId()); store.add(item); }
    @Override public void delete(int id) { store.removeIf(x -> x.getId() == id); }
    @Override public Notification findById(int id) { return store.stream().filter(x -> x.getId()==id).findFirst().orElse(null); }
    @Override public List<Notification> findAll() { return new ArrayList<>(store); }
}
