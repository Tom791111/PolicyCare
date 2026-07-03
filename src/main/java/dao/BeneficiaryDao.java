
package dao;
import java.util.*;
import model.Beneficiary;
public interface BeneficiaryDao {
    void add(Beneficiary item);
    void update(Beneficiary item);
    void delete(int id);
    Beneficiary findById(int id);
    List<Beneficiary> findAll();
}
