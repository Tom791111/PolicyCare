package service;
import java.util.*; import model.*;
public interface PolicyService { void save(Policy p); void delete(int id); Policy findById(int id); List<Policy> findAll(); List<Policy> search(String keyword); Summary summary(); }
