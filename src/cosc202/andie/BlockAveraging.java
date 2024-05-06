package cosc202.andie;

import java.awt.image.*;

public class BlockAveraging implements ImageOperation, java.io.Serializable {
    /** The specified width of the averaged block */
    private final int BLOCKWIDTH;
    /** The specified height of the averaged block */
    private final int BLOCKHEIGHT;

    /**
     * <p>
     * Create a new BlockAveraging operation with a width of {@link blockWidth} and
     * a height
     * of {@link blockHeight}
     * 
     * @param blockWidth  The specified width of the averaged block
     * @param blockHeight The specified height of the averaged block
     *                    </p>
     */
    BlockAveraging(int blockWidth, int blockHeight) {
        this.BLOCKHEIGHT = blockHeight;
        this.BLOCKWIDTH = blockWidth;
    }

    // Put a thing here
    public BufferedImage apply(BufferedImage input) {
        // int numBlocksX = input.getWidth()/blockWidth + 1;
        // int numBlocksY = input.getHeight()/blockHeight + 1;
        // Increment x and y in block sized intevals
        for (int y = 0; y < input.getHeight(); y = y + BLOCKHEIGHT) {

            for (int x = 0; x < input.getWidth(); x = x + BLOCKWIDTH) {
                System.out.println(x + "  " + y);
                int i = 0;
                int blockWidth = BLOCKWIDTH; // So it can be trimmed down later in edge cases
                int blockHeight = BLOCKHEIGHT;
                int sumA = 0;// Running sum of each channel
                int sumR = 0;
                int sumG = 0;
                int sumB = 0;
                // Using while loops instead of for loops should prevent out of bounds errors

                while (i < blockHeight) {

                    if ((y + i) > input.getHeight()) {
                        blockHeight = i;
                        break;
                    }
                    int j = 0;
                    while (j < blockWidth) {
                        if ((x + j) > input.getWidth()) {
                            blockWidth = j;// If edge cut off, resize block to edge distance
                            break;
                        }
                        int argb = input.getRGB(x, y);
                        int a = (argb & 0xFF000000) >>> 24;
                        int r = (argb & 0x00FF0000) >> 16;
                        int g = (argb & 0x0000FF00) >> 8;
                        int b = (argb & 0x000000FF);
                        sumA += a;
                        sumR += r;
                        sumG += g;
                        sumB += b;
                        j++;
                    }
                    i++;
                }
                sumA /= (blockHeight * blockWidth);
                sumR /= (blockHeight * blockWidth);
                sumG /= (blockHeight * blockWidth);
                sumB /= (blockHeight * blockWidth);

                int sumARGB = (sumA << 24) | (sumR << 16) | (sumG << 8) | sumB;
                for (i = 0; i < blockHeight; i++) {//Something must go wrong here at maximum x
                    for (int j = 0; j < blockWidth; j++) {
                        try{
                            input.setRGB(x + i, y + j, sumARGB);
                        }catch(Exception ArrayIndexOutOfBoundsException){
                            
                        }
                    }
                }
            }
            System.out.println("Test");
        }

        return input;
    }

}
