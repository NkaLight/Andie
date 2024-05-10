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
        // Pairs: y and i, x and j
        for (int y = 0; y < input.getHeight(); y = y + BLOCKHEIGHT) {
            //System.out.println(y);
            for (int x = 0; x < input.getWidth(); x = x + BLOCKWIDTH) {

                int i = 0;
                int blockWidth = BLOCKWIDTH; // So it can be trimmed down later in edge cases
                int blockHeight = BLOCKHEIGHT;
                double sumA = 0;// Running sum of each channel
                double sumR = 0;
                double sumG = 0;
                double sumB = 0;
                // Using while loops instead of for loops should prevent out of bounds errors

                while (i < blockHeight) {

                    if ((y + i) > input.getHeight()) {
                        blockHeight = i;
                        //System.out.println(i);
                        break;
                    }

                    int j = 0;
                    while (j < blockWidth) {
                        try {

                            int argb = input.getRGB(x + j, y + i);
                            int a = (argb & 0xFF000000) >>> 24;
                            int r = (argb & 0x00FF0000) >> 16;
                            int g = (argb & 0x0000FF00) >> 8;
                            int b = (argb & 0x000000FF);
                            sumA += a;

                            sumR += r;
                            sumG += g;
                            sumB += b;
                            j++;
                        } catch (Exception ArrayIndexOutOfBoundsException) {
                            if (j != 0)//Would set width to zero when out of bounds on bottom
                                blockWidth = j;
                            break;
                        }

                        // System.out.println(y + " " + x + " " + i + " " + j);
                    }
                    i++;
                }
                //System.out.println(sumR + "  " + x + "  " + y + "  " + (blockHeight * blockWidth) + "  "
                //        + (sumR / (blockHeight * blockWidth)) + "  " + blockHeight + "  " + blockWidth);
                // System.out.println(sumG + " " + x + " " + y + " " + (blockHeight *
                // blockWidth) + " "
                // + (sumG / (blockHeight * blockWidth)));
                // System.out.println(sumB + " " + x + " " + y + " " + (blockHeight *
                // blockWidth) + " "
                // + (sumB / (blockHeight * blockWidth)));
                sumA = sumA / (blockHeight * blockWidth);
                sumR = sumR / (blockHeight * blockWidth);
                sumG = sumG / (blockHeight * blockWidth);
                sumB = sumB / (blockHeight * blockWidth);

                int sumARGB = ((int) sumA << 24) | ((int) sumR << 16) | ((int) sumG << 8) | (int) sumB;
                for (i = 0; i < BLOCKHEIGHT; i++) {
                    for (int j = 0; j < BLOCKWIDTH; j++) {
                        try {
                            input.setRGB(x + j, y + i, sumARGB);
                        } catch (Exception ArrayIndexOutOfBoundsException) {
                            break;
                        }
                    }
                }
            }
            //System.out.println("Test");
        }

        return input;
    }

}
