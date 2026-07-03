
package dao;
import java.util.*;
import model.Role;
public interface RoleDao {
    void add(Role item);
    void update(Role item);
    void delete(int id);
    Role findById(int id);
    List<Role> findAll();
}
