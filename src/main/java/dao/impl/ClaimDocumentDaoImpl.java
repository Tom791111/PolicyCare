
package dao.impl;
import dao.ClaimDocumentDao;
import model.ClaimDocument;
import java.util.*;
public class ClaimDocumentDaoImpl implements ClaimDocumentDao {
    private final List<ClaimDocument> store = new ArrayList<>();
    @Override public void add(ClaimDocument item) { store.add(item); }
    @Override public void update(ClaimDocument item) { delete(item.getId()); store.add(item); }
    @Override public void delete(int id) { store.removeIf(x -> x.getId() == id); }
    @Override public ClaimDocument findById(int id) { return store.stream().filter(x -> x.getId()==id).findFirst().orElse(null); }
    @Override public List<ClaimDocument> findAll() { return new ArrayList<>(store); }
}
