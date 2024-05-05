package cosc202.andie;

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

    private double cB;
    /**
     * <p>
     * Create a new BrightnessAdjustment operation.
     * </p>
     */
    BrightnessAdjustment(double cB) {
        this.cB = cB;//brightness percentage change e.g. 50% represented as 50.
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
     * @param cB The brightness change 
     * @return The resulting brightness adjusted image.
     */
    public BufferedImage apply(BufferedImage input) {
        for (int y = 0; y < input.getHeight(); ++y) {
            for (int x = 0; x < input.getWidth(); ++x) {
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
