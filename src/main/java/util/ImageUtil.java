
package util;
public class ImageUtil {
    private ImageUtil(){}
    public static boolean isImage(String path){ return path != null && path.matches("(?i).+\\.(png|jpg|jpeg|gif)$"); }
}
