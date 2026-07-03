
package dao.impl;
import dao.PropertyDao;
import model.Property;
import java.util.*;
public class PropertyDaoImpl implements PropertyDao {
    private final List<Property> store = new ArrayList<>();
    @Override public void add(Property item) { store.add(item); }
    @Override public void update(Property item) { delete(item.getId()); store.add(item); }
    @Override public void delete(int id) { store.removeIf(x -> x.getId() == id); }
    @Override public Property findById(int id) { return store.stream().filter(x -> x.getId()==id).findFirst().orElse(null); }
    @Override public List<Property> findAll() { return new ArrayList<>(store); }
}
