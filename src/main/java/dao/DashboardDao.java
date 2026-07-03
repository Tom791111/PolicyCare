
package dao;
import java.util.*;
import model.Dashboard;
public interface DashboardDao {
    void add(Dashboard item);
    void update(Dashboard item);
    void delete(int id);
    Dashboard findById(int id);
    List<Dashboard> findAll();
}
