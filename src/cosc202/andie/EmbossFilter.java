package cosc202.andie;

import java.awt.image.*;
import java.util.*;
import java.text.*;
import cosc202.andie.ConvOp;
import java.awt.Rectangle;

/**
 * <p>
 * ImageOperation to apply an Emboss filter.
 * </p>
 * 
 * <p>
 * A Emboss filter enhances the differences between two values of opposite pixels.
 * There are 8 implemented ways this is done.
 * This can be implemented by a convolution and IGNORES alpha values as to see the image.)
 * </p>
 * 
 * <p> s
 * <a href="https://creativecommons.org/licenses/by-nc-sa/4.0/">CC BY-NC-SA 4.0</a>
 * </p>
 * 
 * @see java.awt.image.ConvolveOp
 * @author Ryan Wilks, Steven Mills, who made Mean Filter, which this is based off of.
 * @version 1.0
 */

public class EmbossFilter implements ImageOperation, java.io.Serializable{
    /**
     * The size of filter to apply. A radius of 1 is a 3x3 filter, a radius of 2 a 5x5 filter, and so forth.
     * Currently, the only possible value is 1, this is just here incase more radius values are to be implemented.
     */
    private int radius;
    private boolean negOffSet;
    private int arrayChoice;
    private boolean negativeFilter = true;
    private Rectangle selected = null;

     /**
     * <p>
     * Construct a Emboss filter with the size of 3 x 3 and if a negative offset wants to be added.
     * </p
     * @param negOffSet If a negative offset is to be added to the output.
     */
    EmbossFilter(boolean negOffSet, int arrayChoice, Rectangle selected) {
        this.radius = 1;
        this.negOffSet = negOffSet;
        this.arrayChoice = arrayChoice;
        this.selected=selected;
    }
    
    /**
     * <p>
     * Construct a Emboss filter with the size of 3 x 3.
     * </p
     */
    EmbossFilter() {
        this.radius = 1;
        this.negOffSet = false;
        this.arrayChoice = 0;
    }

    /**
     * <p>
     * Apply a Emboss filter to an image.
     * </p>
     * 
     * <p>
     * The Emboss filter is implemented via convolution.
     * The size of the convolution kernel is specified by the {@link radius}.  
     * Larger radii lead to stronger sharpening.
     * </p>
     * 
     * @param input The image to apply the Sharpening filter to.
     * @return The resulting (sharpened)) image.
     */
    public BufferedImage apply(BufferedImage input) {
        float [][] array = {{0, 0, 0,
                            1f, 0, -1f,
                            0, 0, 0}, /*LEFT*/
                            {1f, 0, 0,
                            0, 0, 0,
                            0, 0, -1f}, /*UP LEFT*/
                            {0, 1f, 0,
                            0, 0, 0,
                            0, -1f, 0}, /*UP*/
                            {0, 0, 1f,
                            0, 0, 0,
                            -1f, 0, 0}, /*UP RIGHT*/
                            {0, 0, 0,
                            -1f, 0, 1f,
                            0, 0, 0}, /*RIGHT*/
                            {-1f, 0, 0,
                            0, 0, 0,
                            0, 0, 1f}, /*DOWN RIGHT*/
                            {0, -1f, 0,
                            0, 0, 0,
                            0, 1f, 0}, /*DOWN*/
                            {0, 0, -1f,
                            0, 0, 0,
                            1f, 0, 0}}; /*DOWN LEFT*/
        Kernel kernel = new Kernel(2*radius+1, 2*radius+1, array[arrayChoice]);

        if(selected==null) selected = new Rectangle(input.getWidth(), input.getHeight());
        int w = selected.width;
        int h = selected.height;
        BufferedImage rectangle = new BufferedImage(w,h,BufferedImage.TYPE_INT_ARGB);
        for(int x = 0; x < w; x++){
            for(int y = 0; y < h; y++){
                rectangle.setRGB(x,y,input.getRGB(x+selected.x,y+selected.y));
            }
        }

        rectangle = ConvOp.convOp(rectangle, kernel, radius, negOffSet, negativeFilter);

        for(int x = 0; x < w; x++){
            for(int y = 0; y < h; y++){
                input.setRGB(x+selected.x,y+selected.y,rectangle.getRGB(x,y));
            }
        }
        return input;
    }
}
