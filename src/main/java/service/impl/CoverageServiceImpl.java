
package service.impl;
import service.CoverageService;
public class CoverageServiceImpl implements CoverageService {
    @Override public String getModuleName() { return "Coverage"; }
    @Override public boolean executeDemo() { return true; }
}
