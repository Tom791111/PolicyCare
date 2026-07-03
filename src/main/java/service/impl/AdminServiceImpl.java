
package service.impl;
import service.AdminService;
public class AdminServiceImpl implements AdminService {
    @Override public String getModuleName() { return "Admin"; }
    @Override public boolean executeDemo() { return true; }
}
