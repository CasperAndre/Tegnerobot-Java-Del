import java.awt.Color;
import java.awt.image.BufferedImage;

public class Dilation {
    public static BufferedImage dilation(String imagePath) {

            Picture picture0 = new Picture(imagePath);
            int width = picture0.width()-1;
            int height = picture0.height()-1;
            Picture picture1 = new Picture(width, height);
            Color white = new Color(255, 255, 255);
            Color black = new Color(0, 0, 0);
            
            for (int y = 0; y < height ; y++) {
                for (int x = 0; x < width ; x++) {
                    picture1.set(x, y, white);
                }
            }
            
            for (int y = 1; y < height -1; y++) {
                for (int x = 1; x < width -1; x++) {
                    if (((int)Luminance.intensity(picture0.get(x, y)) < 100)){
                        for (int i = -1; i < 2; i++){
                            for (int j = -1; j < 2; j++){
                                picture1.set(x + i, y + j, black);
                            }
                        }
                    }
                }
            }
            return picture1.getImage();
        }
}
