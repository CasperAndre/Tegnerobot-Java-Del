//This script takes an image and outputs an array for the drawing robot

import java.awt.image.BufferedImage;
import java.awt.Graphics;
import java.awt.List;
import java.io.File;
import javax.imageio.ImageIO;
import java.io.IOException;
import java.util.*;

public class Main{
    public static void main (String[] args) throws IOException
    {
        String pathName = "images\\kirby_plush.png";
        
        EdgeDetector edge = new EdgeDetector(pathName);
    
        BufferedImage image = edge.getBufferedImage();
        
        Graphics graphics = image.createGraphics();
        
        graphics.drawImage(image,0,0,null);

        ImageIO.write(image, "png", new File("mono_" + pathName));
        
        int[][] finalArray = ScaledArray.convertToArray(new Picture("mono_" + pathName));  

        ArrayList<ArrayList<String>> syntaxList = new ArrayList<ArrayList<String>>();

        for(int i=0; i<finalArray.length;i++){
            syntaxList.add(Syntax.toSegments(finalArray, i));
        }     
        
        for(int i=0; i < syntaxList.size(); i++){
            for(int j = 0; j < syntaxList.get(i).size(); j++){
                System.out.println(syntaxList.get(i).get(j));
            }    
        }

        for(int i=0; i < finalArray.length;i++){
            System.out.println(Arrays.toString(finalArray[i]));
        }
        SendToPLC.send(syntaxList, "127.0.0.1", 12345); 
    }
}
