
package dao.impl;
import dao.PolicyCoverageDao;
import model.PolicyCoverage;
import java.util.*;
public class PolicyCoverageDaoImpl implements PolicyCoverageDao {
    private final List<PolicyCoverage> store = new ArrayList<>();
    @Override public void add(PolicyCoverage item) { store.add(item); }
    @Override public void update(PolicyCoverage item) { delete(item.getId()); store.add(item); }
    @Override public void delete(int id) { store.removeIf(x -> x.getId() == id); }
    @Override public PolicyCoverage findById(int id) { return store.stream().filter(x -> x.getId()==id).findFirst().orElse(null); }
    @Override public List<PolicyCoverage> findAll() { return new ArrayList<>(store); }
}
