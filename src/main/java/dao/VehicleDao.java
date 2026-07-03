
package dao;
import java.util.*;
import model.Vehicle;
public interface VehicleDao {
    void add(Vehicle item);
    void update(Vehicle item);
    void delete(int id);
    Vehicle findById(int id);
    List<Vehicle> findAll();
}
