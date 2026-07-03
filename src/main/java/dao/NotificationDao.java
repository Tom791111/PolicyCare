
package dao;
import java.util.*;
import model.Notification;
public interface NotificationDao {
    void add(Notification item);
    void update(Notification item);
    void delete(int id);
    Notification findById(int id);
    List<Notification> findAll();
}
