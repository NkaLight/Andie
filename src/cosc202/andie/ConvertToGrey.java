package cosc202.andie;
import java.awt.Rectangle;
import java.awt.image.*;

/**
 * <p>
 * ImageOperation to convert an image from colour to greyscale.
 * </p>
 * 
 * <p>
 * The images produced by this operation are still technically colour images,
 * in that they have red, green, and blue values, but each pixel has equal
 * values for red, green, and blue giving a shade of grey.
 * </p>
 * 
 * <p>
 * <a href="https://creativecommons.org/licenses/by-nc-sa/4.0/">CC BY-NC-SA 4.0</a>
 * </p>
 * 
 * @author Steven Mills
 * @version 1.0
 */
public class ConvertToGrey implements ImageOperation, java.io.Serializable {
    /**The rectangle the action will be applied to if select is active. If not, is the entire image*/
    Rectangle rect;
    /**
     * <p>
     * Create a new CovertToGrey operation.
     * </p>
     */
    ConvertToGrey(Rectangle rect) {
        this.rect = rect;
    }

    /**
     * <p>
     * Apply greyscale conversion to an image.
     * </p>
     * 
     * <p>
     * The conversion from red, green, and blue values to greyscale uses a 
     * weighted average that reflects the human visual system's sensitivity 
     * to different wavelengths -- we are most sensitive to green light and 
     * least to blue.
     * </p>
     * 
     * @param input The image to be converted to greyscale
     * @return The resulting greyscale image.
     */
    public BufferedImage apply(BufferedImage input) {
        if(rect == null) rect = new Rectangle(input.getWidth(),input.getHeight());//If no selected rectangle apply to whole image
        int l = rect.x;
        int o = rect.width + l;
        int m = rect.y;
        int n = rect.height + m;
        
        for (int y = m; y < n; ++y) {
            for (int x = l; x < o; ++x) {
                int argb = input.getRGB(x, y);
                int a = (argb & 0xFF000000) >>> 24;
                int r = (argb & 0x00FF0000) >> 16;
                int g = (argb & 0x0000FF00) >> 8;
                int b = (argb & 0x000000FF);

                int grey = (int) Math.round(0.3*r + 0.6*g + 0.1*b);

                argb = (a << 24) | (grey << 16) | (grey << 8) | grey;
                input.setRGB(x, y, argb);
            }
        }
        
        return input;
    }
    
}
