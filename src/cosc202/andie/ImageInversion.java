package cosc202.andie;
import java.awt.Rectangle;
import java.awt.image.*;

/**
 * <p>
 * ImageOperation to convert an image from colour to its color inversion.
 * </p>
 * 
 * <p>
 * The images produced by this operation are identical to the original image except the color values
 * of each pixel are subtracted from 255.
 * </p>
 * 
 * <p>
 * <a href="https://creativecommons.org/licenses/by-nc-sa/4.0/">CC BY-NC-SA 4.0</a>
 * </p>
 * 
 * @author Calan McDermott, Steven Mills who made ConvertToGrey which this is derived from
 * @version 1.0
 */
public class ImageInversion implements ImageOperation, java.io.Serializable {
        /**The rectangle the action will be applied to if select is active. If not, is the entire image*/
        Rectangle rect;
    /**
     * <p>
     * Create a new ImageInversion operation.
     * </p>
     */
    ImageInversion(Rectangle rect) {
        this.rect = rect;
    }

    /**
     * <p>
     * Apply inversion conversion to an image.
     * </p>
     * 
     * <p>
     * The conversion from red, green, and blue values to their inverses consists of subtracting
     * each value from 255, representing white.
     * </p>
     * 
     * @param input The image to be inverted.
     * @return The resulting inverted image.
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

                int invr = 255-r;
                int invg = 255-g;
                int invb = 255-b;

                argb = (a << 24) | (invr << 16) | (invg << 8) | invb;
                input.setRGB(x, y, argb);

            }
            
        }
        
        return input;
    }
}