import java.awt.*;

public class ScaledArray{
    public static int[][] convertToArray(Picture picture, int w, int h) {        
        //Get the dimensions of the image
        double height = picture.height();
        double width = picture.width();
        
        //Create a two-dimensional array with desired size
        int[][] pictureBool = new int[w][h];
        
        double pixelAmount = 0;
        
        //Set the "size" of pixels based on the dimensions of the image and array
        if (height > width){
            pixelAmount = height/pictureBool[0].length;
        }else{
            pixelAmount = width/pictureBool.length;
        }
        
        //For each element in pictureBool, set the value to 1 or 0, using the "intensityPixelcluster" function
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
        
        //Get the color for each pixel corresponding to the array and add it to the grayscale variable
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