
package service.impl;
import service.CompanyService;
public class CompanyServiceImpl implements CompanyService {
    @Override public String getModuleName() { return "Company"; }
    @Override public boolean executeDemo() { return true; }
}
