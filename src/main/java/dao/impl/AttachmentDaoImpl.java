
package dao.impl;
import dao.AttachmentDao;
import model.Attachment;
import java.util.*;
public class AttachmentDaoImpl implements AttachmentDao {
    private final List<Attachment> store = new ArrayList<>();
    @Override public void add(Attachment item) { store.add(item); }
    @Override public void update(Attachment item) { delete(item.getId()); store.add(item); }
    @Override public void delete(int id) { store.removeIf(x -> x.getId() == id); }
    @Override public Attachment findById(int id) { return store.stream().filter(x -> x.getId()==id).findFirst().orElse(null); }
    @Override public List<Attachment> findAll() { return new ArrayList<>(store); }
}
