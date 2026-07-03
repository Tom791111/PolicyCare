
package dao;
import java.util.*;
import model.Agent;
public interface AgentDao {
    void add(Agent item);
    void update(Agent item);
    void delete(int id);
    Agent findById(int id);
    List<Agent> findAll();
}
