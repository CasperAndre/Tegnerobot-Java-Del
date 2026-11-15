import java.awt.Color;
import java.awt.image.BufferedImage;

/**
 *
 * @author ancla
 */
public class EdgeDetector {

    private final String imagePath;

    /**
     * 
     * @param imagePath Path of the image to perform edgedetection on.
     */
    public EdgeDetector(String imagePath) {
        this.imagePath = imagePath;
    }

    private int binaryTruncate(int a) {
        if (a < 127) {
            return 0;
        } else {
            return 255;
        }
    }

    /**
     * This method performs edge-detection of the image on the path provided to the constructor, and returns a BufferedImage representation of the result.
     * @return A BufferedImage-object representation of the image provided.
     */
    public BufferedImage getBufferedImage() {

        //Create the horizontal and vertical Sobel operator
        int[][] filter1 = {
            {-1, 0, 1},
            {-2, 0, 2},
            {-1, 0, 1}
        };

        int[][] filter2 = {
            {1, 2, 1},
            {0, 0, 0},
            {-1, -2, -1}
        };

        //Create a new picture 2 pixels smaller in width and height
        Picture picture0 = new Picture(imagePath);
        int width = picture0.width()-2;
        int height = picture0.height()-2;
        Picture picture1 = new Picture(width, height);

        //The following code is run for each pixel in the image
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {

                // get 3-by-3 array of colors in neighborhood
                int[][] gray = new int[3][3];
                for (int i = 0; i < 3; i++) {
                    for (int j = 0; j < 3; j++) {
                        gray[i][j] = (int) Luminance.intensity(picture0.get(x + i, y + j));
                    }
                }

                // apply filter
                int gray1 = 0, gray2 = 0;
                for (int i = 0; i < 3; i++) {
                    for (int j = 0; j < 3; j++) {
                        gray1 += gray[i][j] * filter1[i][j];
                        gray2 += gray[i][j] * filter2[i][j];
                    }
                }

                //The formula for magnitude is used and the current pixel in the new picture is set to the right color
                int magnitude = 255 - binaryTruncate((int) Math.sqrt(gray1 * gray1 + gray2 * gray2));
                Color grayscale = new Color(magnitude, magnitude, magnitude);
                picture1.set(x, y, grayscale);

            }
        }

        return picture1.getImage();
    }
}
