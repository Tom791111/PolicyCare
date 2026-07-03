
package dao;
import java.util.*;
import model.Company;
public interface CompanyDao {
    void add(Company item);
    void update(Company item);
    void delete(int id);
    Company findById(int id);
    List<Company> findAll();
}
