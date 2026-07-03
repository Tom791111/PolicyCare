
package dao.impl;
import dao.AddressDao;
import model.Address;
import java.util.*;
public class AddressDaoImpl implements AddressDao {
    private final List<Address> store = new ArrayList<>();
    @Override public void add(Address item) { store.add(item); }
    @Override public void update(Address item) { delete(item.getId()); store.add(item); }
    @Override public void delete(int id) { store.removeIf(x -> x.getId() == id); }
    @Override public Address findById(int id) { return store.stream().filter(x -> x.getId()==id).findFirst().orElse(null); }
    @Override public List<Address> findAll() { return new ArrayList<>(store); }
}
