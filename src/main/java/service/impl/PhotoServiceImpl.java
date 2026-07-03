
package service.impl;
import service.PhotoService;
public class PhotoServiceImpl implements PhotoService {
    @Override public String getModuleName() { return "Photo"; }
    @Override public boolean executeDemo() { return true; }
}
