package dao;
import java.util.*; import model.Policy;
public interface PolicyDao { void insert(Policy p); void update(Policy p); void delete(int id); Policy findById(int id); List<Policy> findAll(); List<Policy> search(String keyword); }
