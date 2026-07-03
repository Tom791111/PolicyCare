
package dao;
import java.util.*;
import model.Address;
public interface AddressDao {
    void add(Address item);
    void update(Address item);
    void delete(int id);
    Address findById(int id);
    List<Address> findAll();
}
