package dao;
import model.User;
public interface UserDao { User login(String email,String password); void register(User user); }
