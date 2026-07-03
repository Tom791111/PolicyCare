
package util;
public class DateUtil {
    private DateUtil(){}
    public static String today(){ return java.time.LocalDate.now().toString(); }
}
