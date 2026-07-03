
package dao;
import java.util.*;
import model.ClaimDocument;
public interface ClaimDocumentDao {
    void add(ClaimDocument item);
    void update(ClaimDocument item);
    void delete(int id);
    ClaimDocument findById(int id);
    List<ClaimDocument> findAll();
}
