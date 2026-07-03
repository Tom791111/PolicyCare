
package dao;
import java.util.*;
import model.PaymentRecord;
public interface PaymentRecordDao {
    void add(PaymentRecord item);
    void update(PaymentRecord item);
    void delete(int id);
    PaymentRecord findById(int id);
    List<PaymentRecord> findAll();
}
