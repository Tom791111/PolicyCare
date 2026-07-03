
package dao;
import java.util.*;
import model.LoginLog;
public interface LoginLogDao {
    void add(LoginLog item);
    void update(LoginLog item);
    void delete(int id);
    LoginLog findById(int id);
    List<LoginLog> findAll();
}
