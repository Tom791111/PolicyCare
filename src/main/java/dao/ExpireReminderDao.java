
package dao;
import java.util.*;
import model.ExpireReminder;
public interface ExpireReminderDao {
    void add(ExpireReminder item);
    void update(ExpireReminder item);
    void delete(int id);
    ExpireReminder findById(int id);
    List<ExpireReminder> findAll();
}
