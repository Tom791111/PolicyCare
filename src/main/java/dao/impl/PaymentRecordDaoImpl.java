
package dao.impl;
import dao.PaymentRecordDao;
import model.PaymentRecord;
import java.util.*;
public class PaymentRecordDaoImpl implements PaymentRecordDao {
    private final List<PaymentRecord> store = new ArrayList<>();
    @Override public void add(PaymentRecord item) { store.add(item); }
    @Override public void update(PaymentRecord item) { delete(item.getId()); store.add(item); }
    @Override public void delete(int id) { store.removeIf(x -> x.getId() == id); }
    @Override public PaymentRecord findById(int id) { return store.stream().filter(x -> x.getId()==id).findFirst().orElse(null); }
    @Override public List<PaymentRecord> findAll() { return new ArrayList<>(store); }
}
