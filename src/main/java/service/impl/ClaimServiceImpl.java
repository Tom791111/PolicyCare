
package service.impl;
import service.ClaimService;
public class ClaimServiceImpl implements ClaimService {
    @Override public String getModuleName() { return "Claim"; }
    @Override public boolean executeDemo() { return true; }
}
