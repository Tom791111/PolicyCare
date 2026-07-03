
package dao;
import java.util.*;
import model.PolicyType;
public interface PolicyTypeDao {
    void add(PolicyType item);
    void update(PolicyType item);
    void delete(int id);
    PolicyType findById(int id);
    List<PolicyType> findAll();
}
