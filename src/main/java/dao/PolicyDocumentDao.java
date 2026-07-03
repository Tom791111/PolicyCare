
package dao;
import java.util.*;
import model.PolicyDocument;
public interface PolicyDocumentDao {
    void add(PolicyDocument item);
    void update(PolicyDocument item);
    void delete(int id);
    PolicyDocument findById(int id);
    List<PolicyDocument> findAll();
}
