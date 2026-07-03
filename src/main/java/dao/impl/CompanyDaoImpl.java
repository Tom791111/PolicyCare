
package dao.impl;
import dao.CompanyDao;
import model.Company;
import java.util.*;
public class CompanyDaoImpl implements CompanyDao {
    private final List<Company> store = new ArrayList<>();
    @Override public void add(Company item) { store.add(item); }
    @Override public void update(Company item) { delete(item.getId()); store.add(item); }
    @Override public void delete(int id) { store.removeIf(x -> x.getId() == id); }
    @Override public Company findById(int id) { return store.stream().filter(x -> x.getId()==id).findFirst().orElse(null); }
    @Override public List<Company> findAll() { return new ArrayList<>(store); }
}
