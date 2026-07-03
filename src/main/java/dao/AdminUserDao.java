
package dao;
import java.util.*;
import model.AdminUser;
public interface AdminUserDao {
    void add(AdminUser item);
    void update(AdminUser item);
    void delete(int id);
    AdminUser findById(int id);
    List<AdminUser> findAll();
}
