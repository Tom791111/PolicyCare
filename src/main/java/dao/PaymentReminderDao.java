
package dao;
import java.util.*;
import model.PaymentReminder;
public interface PaymentReminderDao {
    void add(PaymentReminder item);
    void update(PaymentReminder item);
    void delete(int id);
    PaymentReminder findById(int id);
    List<PaymentReminder> findAll();
}
