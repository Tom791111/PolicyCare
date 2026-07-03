
package dao;
import java.util.*;
import model.Payment;
public interface PaymentDao {
    void add(Payment item);
    void update(Payment item);
    void delete(int id);
    Payment findById(int id);
    List<Payment> findAll();
}
