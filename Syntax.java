import java.util.ArrayList;

public class Syntax {
    public static ArrayList<String> toSegments(int[][] drawingArray, int line) {
        int width = drawingArray.length;
        ArrayList<String> segmentList = new ArrayList<String>();
        String segment = "";
        if(line == 0) {segmentList.add("U0,0|");}

        if (line%2 == 0) {
            for (int x = 0; x < width; x++) {
                if (x == width - 1 || drawingArray[x + 1][line] != drawingArray[x][line]) {
                    if (drawingArray[x][line] == 1) {
                        segment = "D";
                    } 
                    else {
                        segment = "U";
                    }
                    segmentList.add(segment + (x + 1) + "," + line + "|");
                }
            }
            segmentList.add("U" + width + "," + (line + 1) + "|");
            return segmentList;
        }
        else {
            for (int x = width - 1; x >= 0; x--) {
                if (x == 0 || drawingArray[x - 1][line] != drawingArray[x][line]) {
                    if (drawingArray[x][line] == 1) {
                            segment = "D";
                    } 
                    else {
                        segment = "U";
                    }
                    segmentList.add(segment + x + "," + line + "|");
                }
            }
            segmentList.add(segment + "U0," + (line + 1) + "|");
            return segmentList;
        }
    }
}