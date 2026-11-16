import java.awt.Color;
import java.awt.image.BufferedImage;

public class Dilation {
    public static BufferedImage dilation(String imagePath, int numPixels) {

            Picture picture0 = new Picture(imagePath);
            int width = picture0.width()-numPixels;
            int height = picture0.height()-numPixels;
            Picture picture1 = new Picture(width, height);
            Color white = new Color(255, 255, 255);
            Color black = new Color(0, 0, 0);
            
            for (int y = 0; y < height ; y++) {
                for (int x = 0; x < width ; x++) {
                    picture1.set(x, y, white);
                }
            }
            
            for (int y = numPixels; y < height -numPixels; y++) {
                for (int x = numPixels; x < width -numPixels; x++) {
                    if (((int)Luminance.intensity(picture0.get(x, y)) < 100)){
                        for (int i = -numPixels; i < numPixels+1; i++){
                            for (int j = -numPixels; j < numPixels+1; j++){
                                picture1.set(x + i, y + j, black);
                            }
                        }
                    }
                }
            }
            return picture1.getImage();
    }

    public static BufferedImage scaler(String imagePath){
        Picture picture0 = new Picture(imagePath);
        int width = picture0.width();
        int height = picture0.height();
        
        if(width*height > 8000000){
            return dilation(imagePath, 4);
        }
        else if(width*height > 3000000){
            return dilation(imagePath,3);
        }
        else if(width*height > 1000000){
            return dilation(imagePath, 2);
        }
        else if(width*height > 122500){
            return dilation(imagePath, 1);
        }
        else if(width*height > 0){
            return dilation(imagePath, 0);
        }
        else{return dilation(imagePath, 0);}
    }    

}
