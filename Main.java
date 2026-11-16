//This script takes an image and sends commands to the drawing robot.

import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;
import java.io.IOException;
import java.util.*;

public class Main{
    public static void main (String[] args) throws IOException
    {
        //The path for the image to be processed
        String pathName = "images\\kirby.png";
        
        //Creates a new edgedetector with the chosen image
        EdgeDetector edge = new EdgeDetector(pathName);
    
        //A new bufferedImage is created from the original, this is the actual edgedetection
        BufferedImage image = edge.getBufferedImage();

        //Saves the image in the "mono_images" folder
        ImageIO.write(image, "png", new File("mono_" + pathName));

        //cleans up the edge detected image
        BufferedImage cleanImage = PictureCleanUp.cleanUp("mono_"+ pathName);

        //Saves the clean image in the "clean_images" folder
        ImageIO.write(cleanImage, "png", new File("clean_" + pathName));

        //Dilates the clean image
        BufferedImage dilatedImage = Dilation.scaler("clean_" + pathName);

        //Saves the dilated image in the "dilated_images" folder
        ImageIO.write(dilatedImage, "png", new File("dilated_" + pathName));

        //Creates a two-dimensional int-array based on the dilated image, the function is also given a width and height as input
        int[][] finalArray = ScaledArray.convertToArray(new Picture("dilated_" + pathName), 100, 100);  

        //Creates a arraylist of arraylists to store the commands in an ordered manner
        ArrayList<ArrayList<String>> syntaxList = new ArrayList<ArrayList<String>>();

        //Adds an arraylist of commands to syntaxList for each line in finalArray.
        for(int i = 0; i < finalArray.length; i++){
            syntaxList.add(Syntax.toSegments(finalArray, i));
        }     
        
        //Run the send() function using the list of commands, IP and port.
        SendToPLC.send(syntaxList, "127.0.0.1", 12345); 
    }
}
