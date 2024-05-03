package cosc202.andie;
import java.awt.image.*;

/**
 * <p>
 * Image Operation to convert an image default brightness to a another brightness.
 * </p>
 * 
 * <p>
 * The images produced like many other filters are still technically colour images,
 * in that they are made up of ratios of red, green & blue, but now the 
 * </p>
 */

public class BrightnessAdjustment{
    /**
     * <p>
     * Create a new BrightnessAdjustment operation
     * </p>
     */
    BrightnessAdjustment(){}

    /**
     * <p>
     * Apply a Brightness adjustment to an image. 
     * </p>
     * 
     * <p>
     * We adjust the image brightness, by rescaling the alpha and colour components 
     * </p>
     * 
     * @param input The BufferedImage image, which its brightness will be adjusted
     * @param scale The scale factor to manage how much an image's brightness will be adjusted.
     */
    public BufferedImage apply(BufferedImage input, float scale){
        RescaleOp rescaleOp = new RescaleOp(scale, 15, null);
        rescaleOp.filter(input, input); 
        return input;
    }
    
}
