
package util;
public class FileUtil {
    private FileUtil(){}
    public static boolean exists(String path){ return path != null && new java.io.File(path).exists(); }
}
