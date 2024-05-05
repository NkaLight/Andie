package cosc202.andie;


import java.awt.image.*;

/**
 * <p>
 * ContrastAdjustment to adjust the image constrast
 * </p>
 * 
 * <p>
 * The images produced by this operation has the red, blue, green which
 * are adjusted for change in contrast.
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
public class ContrastAdjustment implements ImageOperation, java.io.Serializable {

    private double c;
    /**
     * <p>
     * Create a new ContrastAdjustment operation.
     * </p>
     */
    ContrastAdjustment(double c) {
        this.c = c;
    }

    /**
     * <p>
     * The constrast adjustment is applied by
     * adjusting the red, blue, green and blue channels 
     * respectufully.
     * </p>
     * 
     * <p>
     * The adjustment of the constrast is applied 
     * </p>
     * 
     * @param input The image where its constrast will be adjusted
     * @param cB The constrast change 
     * @return The resulting constrast adjusted image.
     */
    public BufferedImage apply(BufferedImage input) {
        for (int y = 0; y < input.getHeight(); ++y) {
            for (int x = 0; x < input.getWidth(); ++x) {
                int argb = input.getRGB(x, y);
                int a = (argb & 0xFF000000) >> 24;
                int r = (argb & 0x00FF0000) >> 16;
                int g = (argb & 0x0000FF00) >> 8;
                int b = (argb & 0x000000FF);

                /*Operations to adjust the contrast */
                r = (int) Math.min(255, Math.max(0, ((1 + c/100) * (r - 127.5) + 127.5)));
                g = (int) Math.min(255, Math.max(0, ((1 + c/100) * (g - 127.5) + 127.5)));
                b = (int) Math.min(255, Math.max(0, ((1 + c/100) * (b - 127.5) + 127.5)));

                /*Reconstruction the ARGB value from alpha, red, green & blue components */
                argb = (a << 24) | (r << 16) | (g << 8) | b;
                input.setRGB(x, y, argb);
            }
        }
        return input;
    }
    
}

