
package service.impl;
import service.PaymentService;
public class PaymentServiceImpl implements PaymentService {
    @Override public String getModuleName() { return "Payment"; }
    @Override public boolean executeDemo() { return true; }
}
