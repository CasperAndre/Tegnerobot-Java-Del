import java.awt.*;

public class ScaledArray{
    public static int[][] convertToArray(Picture picture) {        
        double height = picture.height();
        double width = picture.width();
        
        int[][] pictureBool = new int[50][50];
        
        double pixelAmount = 0;
        
        if (height > width){
            pixelAmount = height/pictureBool[0].length;
        }else{
            pixelAmount = width/pictureBool.length;
        }
        
        for (int i = 0; i < pictureBool.length; i++){
            for (int j = 0; j < pictureBool[0].length; j++){
                pictureBool[j][i] = intensityPixelcluster(picture, height, width, pictureBool, pixelAmount, i, j);
            }
        }
        return pictureBool;
    }
    
    public static int intensityPixelcluster(Picture picture, double height, double width, int[][] pictureBool, double pixelAmount, int i, int j){
        Color color = picture.get(0,0);
        double grayscale = 0;
        for (double k = i * pixelAmount; k < (i + 1) * pixelAmount; k++){
            for (double l = j * pixelAmount; l < (j + 1) * pixelAmount; l++){
                try{
                    color = picture.get((int)k,(int)l);
            
                    grayscale = grayscale + Luminance.intensity(color);
                } catch(IllegalArgumentException e){
                    return 0;
                }
            }
        }
        grayscale = grayscale/(width/pictureBool.length * height/pictureBool[0].length);
        
        if (grayscale < 125){
            return 1;
        }else{
            return 0;
        }
    }
}