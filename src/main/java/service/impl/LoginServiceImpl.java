
package service.impl;
import service.LoginService;
public class LoginServiceImpl implements LoginService {
    @Override public String getModuleName() { return "Login"; }
    @Override public boolean executeDemo() { return true; }
}
