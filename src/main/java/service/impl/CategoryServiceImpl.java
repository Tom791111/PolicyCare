
package service.impl;
import service.CategoryService;
public class CategoryServiceImpl implements CategoryService {
    @Override public String getModuleName() { return "Category"; }
    @Override public boolean executeDemo() { return true; }
}
