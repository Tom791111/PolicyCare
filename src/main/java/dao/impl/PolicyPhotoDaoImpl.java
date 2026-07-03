
package dao.impl;
import dao.PolicyPhotoDao;
import model.PolicyPhoto;
import java.util.*;
public class PolicyPhotoDaoImpl implements PolicyPhotoDao {
    private final List<PolicyPhoto> store = new ArrayList<>();
    @Override public void add(PolicyPhoto item) { store.add(item); }
    @Override public void update(PolicyPhoto item) { delete(item.getId()); store.add(item); }
    @Override public void delete(int id) { store.removeIf(x -> x.getId() == id); }
    @Override public PolicyPhoto findById(int id) { return store.stream().filter(x -> x.getId()==id).findFirst().orElse(null); }
    @Override public List<PolicyPhoto> findAll() { return new ArrayList<>(store); }
}
