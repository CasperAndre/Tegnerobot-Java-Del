import java.util.ArrayList;
import java.util.Collections;

public class SyntaxV2 {
    public static ArrayList<String> toSegments(int[][] drawingArray, int line) {
        int width = drawingArray[0].length;
        ArrayList<String> segmentList = new ArrayList<String>();
        int x = 0;

        while(x < width){

            //Get the start and end point for a line of 1's
            if(drawingArray[line][x] == 1){
                segmentList.add("U"+x+","+line+"|");
                while(drawingArray[line][x+1] != 0 && x+2 != width){
                    x++;
                }
                segmentList.add("D"+(x+1)+","+line+"|");
            }
            x++;
        }

        //If the line is odd numbered
        if(line%2 == 1){
            //Flip the order of the commands
            Collections.reverse(segmentList);

            //Replace all "D" with "U" and vice versa
            for(int i = 0; i < segmentList.size(); i++){
                if(segmentList.get(i).contains("D")){
                    segmentList.set(i, segmentList.get(i).replace("D", "U"));
                }
                else{
                    segmentList.set(i, segmentList.get(i).replace("U", "D"));
                }
            }
        }

        return segmentList;
    }
}
