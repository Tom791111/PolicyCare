
package service.impl;
import service.ReminderService;
public class ReminderServiceImpl implements ReminderService {
    @Override public String getModuleName() { return "Reminder"; }
    @Override public boolean executeDemo() { return true; }
}
