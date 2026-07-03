
package service.impl;
import service.NotificationService;
public class NotificationServiceImpl implements NotificationService {
    @Override public String getModuleName() { return "Notification"; }
    @Override public boolean executeDemo() { return true; }
}
