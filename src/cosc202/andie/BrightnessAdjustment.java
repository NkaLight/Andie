package cosc202.andie;
import java.awt.Rectangle;

import java.awt.image.*;

/**
 * <p>
 * ImageOperation to adjust the image brightness
 * </p>
 * 
 * <p>
 * The images produced by this operation has the red, blue, green which
 * are adjusted for change in brightness.
 * too
 * </p>
 * 
 * <p>
 * <a href="https://creativecommons.org/licenses/by-nc-sa/4.0/">CC BY-NC-SA 4.0</a>
 * </p>
 * 
 * @author Steven Mills
 * @version 1.0
 */
public class BrightnessAdjustment implements ImageOperation, java.io.Serializable {
    /**The rectangle the action will be applied to if select is active. If not, is the entire image*/
    Rectangle rect;
    private double cB;
    /**
     * <p>
     * Create a new BrightnessAdjustment operation.
     * </p>
     * 
     * 
     */
    BrightnessAdjustment(double cB,Rectangle rect) {
        this.cB = cB;//brightness percentage change e.g. 50% represented as 50.
        this.rect = rect;
    }

    /**
     * <p>
     * The brightness adjustment is applied by
     * adjusting the red, blue, green and blue channels 
     * respectufully.
     * </p>
     * 
     * <p>
     * The adjustment of the brightness is applied 
     * </p>
     * 
     * @param input The image where its brightness will be adjusted
     * @return The resulting brightness adjusted image.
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
                int a = (argb & 0xFF000000) >> 24;
                int r = (argb & 0x00FF0000) >> 16;
                int g = (argb & 0x0000FF00) >> 8;
                int b = (argb & 0x000000FF);

                /*Operations to adjust the brightness */
                r = (int) Math.min(255, Math.max(0, ((r - 127.5) + (127.5*(1 + cB/100)))));
                g = (int) Math.min(255, Math.max(0, ((g - 127.5) + (127.5*(1 + cB/100)))));
                b = (int) Math.min(255, Math.max(0, ((b - 127.5) + (127.5*(1 + cB/100)))));

                /*Reconstruction the ARGB value from alpha, red, green & blue components */
                argb = (a << 24) | (r << 16) | (g << 8) | b;
                input.setRGB(x, y, argb);
            }
        }
        return input;
    }
    
}
