
package dao.impl;
import dao.AdminUserDao;
import model.AdminUser;
import java.util.*;
public class AdminUserDaoImpl implements AdminUserDao {
    private final List<AdminUser> store = new ArrayList<>();
    @Override public void add(AdminUser item) { store.add(item); }
    @Override public void update(AdminUser item) { delete(item.getId()); store.add(item); }
    @Override public void delete(int id) { store.removeIf(x -> x.getId() == id); }
    @Override public AdminUser findById(int id) { return store.stream().filter(x -> x.getId()==id).findFirst().orElse(null); }
    @Override public List<AdminUser> findAll() { return new ArrayList<>(store); }
}
