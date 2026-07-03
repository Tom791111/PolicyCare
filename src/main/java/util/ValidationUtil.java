
package util;
public class ValidationUtil {
    private ValidationUtil(){}
    public static boolean notBlank(String v){ return v != null && !v.trim().isEmpty(); }
}
