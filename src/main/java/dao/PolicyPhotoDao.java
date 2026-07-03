
package dao;
import java.util.*;
import model.PolicyPhoto;
public interface PolicyPhotoDao {
    void add(PolicyPhoto item);
    void update(PolicyPhoto item);
    void delete(int id);
    PolicyPhoto findById(int id);
    List<PolicyPhoto> findAll();
}
