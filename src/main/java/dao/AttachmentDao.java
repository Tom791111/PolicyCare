
package dao;
import java.util.*;
import model.Attachment;
public interface AttachmentDao {
    void add(Attachment item);
    void update(Attachment item);
    void delete(int id);
    Attachment findById(int id);
    List<Attachment> findAll();
}
