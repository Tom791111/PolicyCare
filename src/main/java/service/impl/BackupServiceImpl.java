
package service.impl;
import service.BackupService;
public class BackupServiceImpl implements BackupService {
    @Override public String getModuleName() { return "Backup"; }
    @Override public boolean executeDemo() { return true; }
}
