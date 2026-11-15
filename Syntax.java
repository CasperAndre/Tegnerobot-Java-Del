import java.util.ArrayList;

public class Syntax {
    public static ArrayList<String> toSegments(int[][] drawingArray, int line) {
        int width = drawingArray.length;
        ArrayList<String> segmentList = new ArrayList<String>();
        String segment = "";
        if(line == 0) {segmentList.add("U0,0|");}

        //This if statement checks if the current line's number is even or uneven
        if (line%2 == 0) {

            //This for-loop writes the list of commands for the current line, going right
            for (int x = 0; x < width; x++) {

                //This if-statement checks if x is at the end of the line or the next int in line is different from the current
                if (x == width - 1 || drawingArray[x + 1][line] != drawingArray[x][line]) {
                    segment = command(drawingArray[x][line]);
                    segmentList.add(segment + (x + 1) + "," + line + "|");
                }
            }

            //Adds the command to go down one line
            segmentList.add("U" + width + "," + (line + 1) + "|");
            return segmentList;
        }
        else {

            //This for-loop writes the list of commands for the current line, going left
            for (int x = width - 1; x >= 0; x--) {

                //This if-statement checks if x is at the end of the line or the next int in line is different from the current
                if (x == 0 || drawingArray[x - 1][line] != drawingArray[x][line]) {
                    segment = command(drawingArray[x][line]);
                    segmentList.add(segment + x + "," + line + "|");
                }
            }
            //Adds the command to go down one line
            segmentList.add(segment + "U0," + (line + 1) + "|");
            return segmentList;
        }
    }

    //This function returns either "D" or "U" depending on the int i;
    public static String command(int i){
        if (i == 1) {
            return "D";
        } 
        else {
            return "U";
        }
    }
}