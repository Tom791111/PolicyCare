
package dao;
import java.util.*;
import model.SystemLog;
public interface SystemLogDao {
    void add(SystemLog item);
    void update(SystemLog item);
    void delete(int id);
    SystemLog findById(int id);
    List<SystemLog> findAll();
}
