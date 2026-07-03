
package util;
public class MoneyUtil {
    private MoneyUtil(){}
    public static String nt(java.math.BigDecimal v){ return "NT$ " + (v==null?"0":v.toPlainString()); }
}
