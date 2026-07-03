
package dao.impl;
import dao.AgentDao;
import model.Agent;
import java.util.*;
public class AgentDaoImpl implements AgentDao {
    private final List<Agent> store = new ArrayList<>();
    @Override public void add(Agent item) { store.add(item); }
    @Override public void update(Agent item) { delete(item.getId()); store.add(item); }
    @Override public void delete(int id) { store.removeIf(x -> x.getId() == id); }
    @Override public Agent findById(int id) { return store.stream().filter(x -> x.getId()==id).findFirst().orElse(null); }
    @Override public List<Agent> findAll() { return new ArrayList<>(store); }
}
