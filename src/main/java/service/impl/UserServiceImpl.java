package service.impl;
import dao.UserDao; import dao.impl.UserDaoImpl; import model.User; import service.UserService;
public class UserServiceImpl implements UserService { private UserDao dao=new UserDaoImpl(); public User login(String e,String p){return dao.login(e,p);} public void register(User u){dao.register(u);} }
