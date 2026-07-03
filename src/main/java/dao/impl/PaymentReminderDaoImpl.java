
package dao.impl;
import dao.PaymentReminderDao;
import model.PaymentReminder;
import java.util.*;
public class PaymentReminderDaoImpl implements PaymentReminderDao {
    private final List<PaymentReminder> store = new ArrayList<>();
    @Override public void add(PaymentReminder item) { store.add(item); }
    @Override public void update(PaymentReminder item) { delete(item.getId()); store.add(item); }
    @Override public void delete(int id) { store.removeIf(x -> x.getId() == id); }
    @Override public PaymentReminder findById(int id) { return store.stream().filter(x -> x.getId()==id).findFirst().orElse(null); }
    @Override public List<PaymentReminder> findAll() { return new ArrayList<>(store); }
}
