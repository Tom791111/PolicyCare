
package dao.impl;
import dao.SettingDao;
import model.Setting;
import java.util.*;
public class SettingDaoImpl implements SettingDao {
    private final List<Setting> store = new ArrayList<>();
    @Override public void add(Setting item) { store.add(item); }
    @Override public void update(Setting item) { delete(item.getId()); store.add(item); }
    @Override public void delete(int id) { store.removeIf(x -> x.getId() == id); }
    @Override public Setting findById(int id) { return store.stream().filter(x -> x.getId()==id).findFirst().orElse(null); }
    @Override public List<Setting> findAll() { return new ArrayList<>(store); }
}
