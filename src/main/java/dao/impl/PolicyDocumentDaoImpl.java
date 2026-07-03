
package dao.impl;
import dao.PolicyDocumentDao;
import model.PolicyDocument;
import java.util.*;
public class PolicyDocumentDaoImpl implements PolicyDocumentDao {
    private final List<PolicyDocument> store = new ArrayList<>();
    @Override public void add(PolicyDocument item) { store.add(item); }
    @Override public void update(PolicyDocument item) { delete(item.getId()); store.add(item); }
    @Override public void delete(int id) { store.removeIf(x -> x.getId() == id); }
    @Override public PolicyDocument findById(int id) { return store.stream().filter(x -> x.getId()==id).findFirst().orElse(null); }
    @Override public List<PolicyDocument> findAll() { return new ArrayList<>(store); }
}
