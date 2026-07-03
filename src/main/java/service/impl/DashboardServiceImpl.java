
package service.impl;
import service.DashboardService;
public class DashboardServiceImpl implements DashboardService {
    @Override public String getModuleName() { return "Dashboard"; }
    @Override public boolean executeDemo() { return true; }
}
