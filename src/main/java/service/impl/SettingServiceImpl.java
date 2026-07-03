
package service.impl;
import service.SettingService;
public class SettingServiceImpl implements SettingService {
    @Override public String getModuleName() { return "Setting"; }
    @Override public boolean executeDemo() { return true; }
}
