
package service.impl;
import service.OCRService;
public class OCRServiceImpl implements OCRService {
    @Override public String getModuleName() { return "OCR"; }
    @Override public boolean executeDemo() { return true; }
}
