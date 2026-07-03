
package dao;
import java.util.*;
import model.Setting;
public interface SettingDao {
    void add(Setting item);
    void update(Setting item);
    void delete(int id);
    Setting findById(int id);
    List<Setting> findAll();
}
