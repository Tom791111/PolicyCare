
package dao.impl;
import dao.BeneficiaryDao;
import model.Beneficiary;
import java.util.*;
public class BeneficiaryDaoImpl implements BeneficiaryDao {
    private final List<Beneficiary> store = new ArrayList<>();
    @Override public void add(Beneficiary item) { store.add(item); }
    @Override public void update(Beneficiary item) { delete(item.getId()); store.add(item); }
    @Override public void delete(int id) { store.removeIf(x -> x.getId() == id); }
    @Override public Beneficiary findById(int id) { return store.stream().filter(x -> x.getId()==id).findFirst().orElse(null); }
    @Override public List<Beneficiary> findAll() { return new ArrayList<>(store); }
}
