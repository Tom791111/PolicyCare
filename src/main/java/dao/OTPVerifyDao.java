
package dao;
import java.util.*;
import model.OTPVerify;
public interface OTPVerifyDao {
    void add(OTPVerify item);
    void update(OTPVerify item);
    void delete(int id);
    OTPVerify findById(int id);
    List<OTPVerify> findAll();
}
