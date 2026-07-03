
package service.impl;
import service.ReportService;
public class ReportServiceImpl implements ReportService {
    @Override public String getModuleName() { return "Report"; }
    @Override public boolean executeDemo() { return true; }
}
