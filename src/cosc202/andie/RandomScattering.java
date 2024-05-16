//RandomScattering
package cosc202.andie;

import java.awt.image.*;
import java.util.*;
import java.text.*;
import cosc202.andie.ConvOp;
import java.awt.Rectangle;
/**
 * <p>
 * ImageOperation to apply the Random Scattering filter.
 * </p>
 * 
 * <p>
 * A Random Scattering filter, achieves a blurring effect, by replacing each pixel in the output image with a random pixel from within
 * some radius of the original location.
 * </p>
 * 
 * <p> 
 * <a href="https://creativecommons.org/licenses/by-nc-sa/4.0/">CC BY-NC-SA 4.0</a>
 * </p>
 * 
 * @see java.awt.image.ConvolveOp
 * @author Nkanyiso Owethu Ndlovu
 * @version 1.0
 */
public class RandomScattering implements ImageOperation, java.io.Serializable {
    
    /**-private
     * The size of filter to apply.
     */
    private int radius;
    private Rectangle selected;

    /**
     * <p>
     * Construct a RandomScattering Object.
     * </p>
     * 
     * <p>
     * The size of the filter is the 'radius'. where the pixels within a radius are randomly scattered
     * therefore, the larger the radius, more pixels in the image are randomized to the point
     * where the original image is and the new image has no correlation with each other.
     * </p>
     * 
     * @param radius The radius of the newly constructed RandomScattering
     */
    RandomScattering(int radius, Rectangle selected) {
        this.radius = radius;  
        this.selected = selected;
    }

    /**
     * <p>
     * Construct a RandomScattering with the default size.
     * </p
     * >
     * <p>
     * By default, a RandomScattering has radius 5.
     * </p>
     * 
     * @see RandomScattering(int)
     */
    RandomScattering() {
        this(5, null);
    }

    /**
     * <p> convolution
     * Apply RandomScattering to an image.
     * </p>
     * 
     * <p>
     * The RandomScattering effect is applied through randomly scattering a 
     * pixel, with any pixels across a radius. Therefore, the larger the radius, 
     * the more random the pixels become.
     * </p>
     * 
     * @param input The image to apply the RandomScattering effect too.
     * @return The resulting randomly scattered image.
     =*/

    
    public BufferedImage apply(BufferedImage input) {
        if(selected==null) selected = new Rectangle(input.getWidth(), input.getHeight());
        int w = selected.width;
        int h = selected.height;
        BufferedImage rectangle = new BufferedImage(w,h,BufferedImage.TYPE_INT_ARGB);
        for(int x = 0; x < w; x++){
            for(int y = 0; y < h; y++){
                rectangle.setRGB(x,y,input.getRGB(x+selected.x,y+selected.y));
            }
        }

        Random r = new Random();

        for (int y = 0; y < h; ++y) {
            for (int x = 0; x < w; ++x) {

                //Get the random location by radius at (x, y).
                int rX = x + r.nextInt(2 * radius + 1) - radius;
                int rY = y + r.nextInt(2 * radius + 1) - radius;
                

                // Enusure the coordinate are in range
                rX = Math.max(0, Math.min(w - 1, rX));
                rY = Math.max(0, Math.min(h - 1, rY));

                int ranArgb  = rectangle.getRGB(rX, rY);
                rectangle.setRGB(x, y, ranArgb);
            }
        }

        for(int x = 0; x < w; x++){
            for(int y = 0; y < h; y++){
                input.setRGB(x+selected.x,y+selected.y,rectangle.getRGB(x,y));
            }
        }
        return input;
    }
}
