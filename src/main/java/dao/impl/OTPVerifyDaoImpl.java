
package dao.impl;
import dao.OTPVerifyDao;
import model.OTPVerify;
import java.util.*;
public class OTPVerifyDaoImpl implements OTPVerifyDao {
    private final List<OTPVerify> store = new ArrayList<>();
    @Override public void add(OTPVerify item) { store.add(item); }
    @Override public void update(OTPVerify item) { delete(item.getId()); store.add(item); }
    @Override public void delete(int id) { store.removeIf(x -> x.getId() == id); }
    @Override public OTPVerify findById(int id) { return store.stream().filter(x -> x.getId()==id).findFirst().orElse(null); }
    @Override public List<OTPVerify> findAll() { return new ArrayList<>(store); }
}
