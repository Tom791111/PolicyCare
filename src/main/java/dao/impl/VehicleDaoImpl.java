
package dao.impl;
import dao.VehicleDao;
import model.Vehicle;
import java.util.*;
public class VehicleDaoImpl implements VehicleDao {
    private final List<Vehicle> store = new ArrayList<>();
    @Override public void add(Vehicle item) { store.add(item); }
    @Override public void update(Vehicle item) { delete(item.getId()); store.add(item); }
    @Override public void delete(int id) { store.removeIf(x -> x.getId() == id); }
    @Override public Vehicle findById(int id) { return store.stream().filter(x -> x.getId()==id).findFirst().orElse(null); }
    @Override public List<Vehicle> findAll() { return new ArrayList<>(store); }
}
