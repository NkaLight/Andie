package cosc202.andie;

import java.awt.Rectangle;
import java.awt.image.*;
import java.util.*;
import java.text.*;
import cosc202.andie.ConvOp;
/**
 * <p>
 * ImageOperation to apply a Mean (simple blur) filter.
 * </p>
 * 
 * <p>
 * A Mean filter blurs an image by replacing each pixel by the average of the
 * pixels in a surrounding neighbourhood, and can be implemented by a convolution.
 * </p>
 * 
 * <p> 
 * <a href="https://creativecommons.org/licenses/by-nc-sa/4.0/">CC BY-NC-SA 4.0</a>
 * </p>
 * 
 * @see java.awt.image.ConvolveOp
 * @author Steven Mills and Ryan Wilks, who extended the filter to the full image.
 * @version 1.1
 */
public class MeanFilter implements ImageOperation, java.io.Serializable {
    
    /**-private
     * The size of filter to apply. A radius of 1 is a 3x3 filter, a radius of 2 a 5x5 filter, and so forth.
     */
    private int radius;
    private boolean negOffSet;
    private boolean negativeFilter = false;
    private Rectangle selected;

    /**
     * <p>
     * Construct a Mean filter with the given size.
     * </p>
     * 
     * <p>
     * The size of the filter is the 'radius' of the convolution kernel used.
     * A size of 1 is a 3x3 filter, 2 is 5x5, and so on.
     * Larger filters give a stronger blurring effect.
     * </p>
     * 
     * @param radius The radius of the newly constructed MeanFilter
     */
    MeanFilter(int radius, Rectangle selected) {
        this.radius = radius;
        this.negOffSet = false;    
        this.selected = selected;
    }

    /**
     * <p>
     * Construct a Mean filter with the default size.
     * </p
     * >
     * <p>
     * By default, a Mean filter has radius 1.
     * </p>
     * 
     * @see MeanFilter(int)
     */
    MeanFilter() {
        this(1,null);
        this.negOffSet = false;
    }

    /**
     * <p>
     * Apply a Mean filter to an image.
     * </p>
     * 
     * <p>
     * As with many filters, the Mean filter is implemented via convolution.
     * The size of the convolution kernel is specified by the {@link radius}.  
     * Larger radii lead to stronger blurring.
     * </p>
     * 
     * @param input The image to apply the Mean filter to.
     * @return The resulting blurred image.
     =*/

    
    public BufferedImage apply(BufferedImage input){
        int size = (2*radius+1) * (2*radius+1);
        float [] array = new float[size];
        Arrays.fill(array, 1.0f/size);
        Kernel kernel = new Kernel(2*radius+1, 2*radius+1, array);

        if(selected==null) selected = new Rectangle(input.getWidth(), input.getHeight());
        int w = selected.width;
        int h = selected.height;
        
        BufferedImage rectangle = new BufferedImage(w,h,BufferedImage.TYPE_INT_ARGB);
        for(int x = 0; x < w; x++){
            for(int y = 0; y < h; y++){
                rectangle.setRGB(x,y,input.getRGB(x+selected.x,y+selected.y));
            }
        }
        rectangle = ConvOp.convOp(rectangle,kernel,radius,negOffSet,negativeFilter);

        for(int x = 0; x < w; x++){
            for(int y = 0; y < h; y++){
                input.setRGB(x+selected.x,y+selected.y,rectangle.getRGB(x,y));
            }
        }
        return input;
    }


}
