
package service.impl;
import service.OTPService;
public class OTPServiceImpl implements OTPService {
    @Override public String getModuleName() { return "OTP"; }
    @Override public boolean executeDemo() { return true; }
}
