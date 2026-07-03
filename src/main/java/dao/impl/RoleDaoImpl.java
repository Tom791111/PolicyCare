
package dao.impl;
import dao.RoleDao;
import model.Role;
import java.util.*;
public class RoleDaoImpl implements RoleDao {
    private final List<Role> store = new ArrayList<>();
    @Override public void add(Role item) { store.add(item); }
    @Override public void update(Role item) { delete(item.getId()); store.add(item); }
    @Override public void delete(int id) { store.removeIf(x -> x.getId() == id); }
    @Override public Role findById(int id) { return store.stream().filter(x -> x.getId()==id).findFirst().orElse(null); }
    @Override public List<Role> findAll() { return new ArrayList<>(store); }
}
