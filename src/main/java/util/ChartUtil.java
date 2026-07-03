
package util;
public class ChartUtil {
    private ChartUtil(){}
    public static int percent(double part,double total){ return total == 0 ? 0 : (int)Math.round(part*100/total); }
}
