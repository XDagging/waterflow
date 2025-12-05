package resources;

public class Water {

    boolean canFlowOff(int[][] map, int currentRow, int currentCol) {
        
        if (currentRow-1 < 0 || currentRow+1 >= map.length || currentCol-1 < 0 || currentCol+1 >= map[0].length) {
            return true; // Water has flowed off the map
        }

        int currentValue = map[currentRow][currentCol];
        // top
        if ((map[currentRow+1][currentCol] < currentValue ) && canFlowOff(map, currentRow+1, currentCol)) {
            return true;
        } 
        // bottom
        if ((map[currentRow-1][currentCol] < currentValue ) && canFlowOff(map, currentRow-1, currentCol)) {
            return true;
        }

        // left
        if ((map[currentRow][currentCol-1] < currentValue ) && canFlowOff(map, currentRow, currentCol-1)) {
            return true;
        }

        if ((map[currentRow][currentCol+1] < currentValue ) && canFlowOff(map, currentRow, currentCol+1)) {
            return true;
        }


        return false;
    }
}




