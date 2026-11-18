import java.awt.Color;
import java.awt.image.BufferedImage;

public class PictureCleanUp{
    public static BufferedImage cleanUp(String imagePath) {
        Picture picture0 = new Picture(imagePath);
        int width = picture0.width()-2;
        int height = picture0.height()-2;
        Picture picture1 = new Picture(width, height);

        Color white = new Color(255, 255, 255);
        Color black = new Color(0, 0, 0);

        //Paint the whole new picture white first, so pixels the loop below skips are not black
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                picture1.set(x, y, white);
            }
        }

        for (int y = 2; y < height; y++) {
            for (int x = 2; x < width; x++) {
                // get 5-by-5 array of colors in neighborhood
                int[][] gray = new int[5][5];
                for (int i = -2; i < 3; i++) {
                    for (int j = -2; j < 3; j++) {
                        gray[i+2][j+2] = (int) Luminance.intensity(picture0.get(x + i, y + j));
                    }
                }
            
                //Sums up all the colors in the 5-by-5 array
                int gray1 = 0;
                for (int i = 0; i < 5; i++){
                    for (int j = 0; j < 5; j++){
                        gray1 = gray1 + gray[i][j];
                    }
                }
                
                //Finds the average luminance in the 5-by-5 array
                gray1 = gray1 / (gray.length * gray[0].length);
                
                //Depending on the luminance of the current pixel, and the avg. luminance of the 5-by-5 a color for the pixel is set
                if (((int)Luminance.intensity(picture0.get(x, y)) < 100)){
                    if (gray1 > 160){
                        picture1.set(x, y, white);
                    } 
                    else{
                        picture1.set(x, y, black);
                    }
                } 
                else{
                    if (gray1 < 70){
                        picture1.set(x, y, black);
                    } 
                    else{
                        picture1.set(x, y, white);
                    }
                }
            }
        }

        return picture1.getImage();
    }
}