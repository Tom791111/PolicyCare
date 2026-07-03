
package dao;
import java.util.*;
import model.Property;
public interface PropertyDao {
    void add(Property item);
    void update(Property item);
    void delete(int id);
    Property findById(int id);
    List<Property> findAll();
}
