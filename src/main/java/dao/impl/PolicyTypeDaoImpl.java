
package dao.impl;
import dao.PolicyTypeDao;
import model.PolicyType;
import java.util.*;
public class PolicyTypeDaoImpl implements PolicyTypeDao {
    private final List<PolicyType> store = new ArrayList<>();
    @Override public void add(PolicyType item) { store.add(item); }
    @Override public void update(PolicyType item) { delete(item.getId()); store.add(item); }
    @Override public void delete(int id) { store.removeIf(x -> x.getId() == id); }
    @Override public PolicyType findById(int id) { return store.stream().filter(x -> x.getId()==id).findFirst().orElse(null); }
    @Override public List<PolicyType> findAll() { return new ArrayList<>(store); }
}
