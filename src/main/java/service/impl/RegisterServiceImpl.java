
package service.impl;
import service.RegisterService;
public class RegisterServiceImpl implements RegisterService {
    @Override public String getModuleName() { return "Register"; }
    @Override public boolean executeDemo() { return true; }
}
