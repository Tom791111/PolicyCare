
package dao.impl;
import dao.LoginLogDao;
import model.LoginLog;
import java.util.*;
public class LoginLogDaoImpl implements LoginLogDao {
    private final List<LoginLog> store = new ArrayList<>();
    @Override public void add(LoginLog item) { store.add(item); }
    @Override public void update(LoginLog item) { delete(item.getId()); store.add(item); }
    @Override public void delete(int id) { store.removeIf(x -> x.getId() == id); }
    @Override public LoginLog findById(int id) { return store.stream().filter(x -> x.getId()==id).findFirst().orElse(null); }
    @Override public List<LoginLog> findAll() { return new ArrayList<>(store); }
}
