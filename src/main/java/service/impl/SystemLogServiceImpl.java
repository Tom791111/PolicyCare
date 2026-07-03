
package service.impl;
import service.SystemLogService;
public class SystemLogServiceImpl implements SystemLogService {
    @Override public String getModuleName() { return "SystemLog"; }
    @Override public boolean executeDemo() { return true; }
}
