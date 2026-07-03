
package dao.impl;
import dao.PaymentDao;
import model.Payment;
import java.util.*;
public class PaymentDaoImpl implements PaymentDao {
    private final List<Payment> store = new ArrayList<>();
    @Override public void add(Payment item) { store.add(item); }
    @Override public void update(Payment item) { delete(item.getId()); store.add(item); }
    @Override public void delete(int id) { store.removeIf(x -> x.getId() == id); }
    @Override public Payment findById(int id) { return store.stream().filter(x -> x.getId()==id).findFirst().orElse(null); }
    @Override public List<Payment> findAll() { return new ArrayList<>(store); }
}
