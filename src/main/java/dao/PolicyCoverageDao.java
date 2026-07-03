
package dao;
import java.util.*;
import model.PolicyCoverage;
public interface PolicyCoverageDao {
    void add(PolicyCoverage item);
    void update(PolicyCoverage item);
    void delete(int id);
    PolicyCoverage findById(int id);
    List<PolicyCoverage> findAll();
}
