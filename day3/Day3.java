import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;

public class Day3{    
    public static void main(String[] args) throws IOException{
        String[][] testInput = ReadFile.readFile("test.txt");
        String[][] input = ReadFile.readFile("input.txt");
        
        printArr(testInput);
        
        long start = System.nanoTime();
        long test1 = part1(testInput);
        long test1Time = System.nanoTime() - start;

        start = System.nanoTime();
        long real1 = part1(input);
        long real1Time = System.nanoTime() - start;

        System.out.println("starting test2");
        start = System.nanoTime();
        long test2 = part2(testInput);
        long test2Time = System.nanoTime() - start;
        start = System.nanoTime();
        long real2 = part2(input);
        long real2Time = System.nanoTime() - start;

        printOutput(test1, test1Time, 
            real1, real1Time,
            test2, test2Time,
            real2, real2Time);
    }

    private static long part1(String[][] input){
        int count = 0;
        
        for (int columnIndex = 0; columnIndex < input.length - 1; columnIndex++){
            for (int rowIndex = 0; rowIndex < input[columnIndex].length - 1; rowIndex++){
                if(!input[columnIndex][rowIndex].equals("#")){continue;}

                int rightCoord = rowIndex;
                
                while (rightCoord > -1){
                    rightCoord = scanRight(rightCoord + 1, "#", input[columnIndex]);
                    int downCoord = columnIndex;

                    while (downCoord > -1) {
                        downCoord = scanDown(downCoord + 1, rowIndex, "#", input);

                        if (((rightCoord > -1) && (downCoord > -1)) 
                            && input[downCoord][rightCoord].equals("#")){
                                if((rightCoord - rowIndex) == (downCoord - columnIndex)){
                                    count++;
                            }
                        }
                    }
                }
            }
        }
        
        return count;
    }

    private static long part2(String[][] input){
        int runs = 0;
        ArrayList<int[]> treeCordsList = new ArrayList<int[]>();
        int count = 0;

        for (int i = 0; i < input.length; i++){
            for (int j = 0; j < input[i].length; j++){
                if (input[i][j].equals("#")){
                    treeCordsList.add(new int[] {i, j});
                }
            }
        }

        int[][] treeCords = treeCordsList.toArray(new int[0][0]);

        int n = treeCords.length;

        for (int i = 0; i < n; i++){
            int[] corner1 = treeCords[i];

            for (int j = i + 1; j < n; j++){
                int[] corner2 = treeCords[j]; 

                for (int k = j + 1; k < n; k++){
                    runs++;
                    int[] corner3 = treeCords[k];
                    if (corner3[0] == corner1[0]){continue;} // As the list is sorted, we can guarantee that 1 and 3 don't share a y if they make a square
                    
                    long distance1and2 = squareDistance(corner1, corner2);
                    long distance1and3 = squareDistance(corner1, corner3);
                    long distance2and3 = squareDistance(corner2, corner3);

                    if (distance1and2 != distance1and3 &&
                        distance1and2 != distance2and3 &&
                        distance1and3 != distance2and3){
                        continue;
                    }

                    for(int l = k + 1; l < n; l++){
                        runs++;
                        System.out.println(String.valueOf(runs).length() + ": " + runs);
                        int[] corner4 = treeCords[l];
                        if (corner4[0] == corner1[0]){continue;}
                        
                        long[] dists = {
                            distance1and2,
                            distance1and3,
                            distance2and3,
                            squareDistance(corner1, corner4),
                            squareDistance(corner3, corner4),
                            squareDistance(corner2, corner4)
                        };                                                                                                                                                                                                

                        Arrays.sort(dists);
                        
                        // A square has 4 equal length sides and 2 equal length diagonals.
                        if(dists[0] > 0 && dists[0] == dists[3] && dists[3] != dists[4] && dists[4] == dists[5]){
                            count++;
                        }

                    }
                }
            }
        }

        return count;
    }

    /**
     * Takes a row and a starting point, and looks for the next instance of target
     * Will return the row coord of that point to try and create a rectangle.
     * @param start [int] Where we start looking from
     * @param target [String] What we're looking for
     * @param row [String[]] the row to scan
     * @return [int] the coordinate of the next "#" in the row. Returns -1 if none found
     */
    private static int scanRight(int start, String target, String[] row){
        for (int index = start; index < row.length; index++){
            if (row[index].equals(target)){
                return index;
            }
        }

        return -1;
    } 

    /**
     * Scans down from a given row and column coord
     * @param start [int] the row coord
     * @param rowCoord [int] where in the row you are
     * @param target [String] what you're scanning for
     * @param arr [String[String[]]] the array
     * @return [int] the coordinate of the found target. -1 if none exist
     */
    private static int scanDown(int start, int rowCoord, String target, String[][] arr){
        for (int index = start; index < arr.length; index++){
            if (arr[index][rowCoord].equals(target)){
                return index;
            }
        }

        return -1;
    }

    private static long squareDistance(int[] coord1, int[] coord2){
        return (long) Math.pow((coord2[0] - coord1[0]), 2) + (long) Math.pow((coord2[1] - coord1[1]), 2);
    }

    private static void printArr(String[][] s){
        for (String[] row : s){
            for (String character : row){
                System.out.print(character + " ");
            }
            System.out.println();
        }
    }

    /**
     * Fancy way of printing the output (looks nice)
     * @param test1 [long] the result of test 1
     * @param test1Time [long] how long test 1 took
     * @param real1 [long] the result of real 1
     * @param real1Time [long] how long real 1 took
     * @param test2 [long] the result of test 2
     * @param test2Time [long] how long test 2 took
     * @param real2 [long] the result of real 2
     * @param real2Time [long] how long real 2 took
     */
    private static void printOutput(long test1, long test1Time,
        long real1, long real1Time,
        long test2, long test2Time,
        long real2, long real2Time){
        
        String test1Values = "Test case: "    + test1 + " (took " + ms(test1Time) + ") ";
        String real1Values = "| Real input: " + real1 + " (took " + ms(real1Time) + ")";
        
        String test2Values = "Test case: "    + test2 + " (took " + ms(test2Time) + ") ";
        String real2Values = "| Real input: " + real2 + " (took " + ms(real2Time) + ")";

        String part1Values = test1Values + real1Values;
        String part2Values = test2Values + real2Values;

        int lineWidth = Math.max(part1Values.length(), part2Values.length()) + 4;

        String separator = "|" + "-".repeat(lineWidth - 2) + "|";

        System.out.println(separator);
        System.out.println(pad("Solution", lineWidth));
        System.out.println(separator);

        System.out.println(pad("Part 1", lineWidth));
        System.out.println(pad(part1Values, lineWidth));
        System.out.println(separator);

        System.out.println(pad("Part 2", lineWidth));
        System.out.println(pad(part2Values, lineWidth));
        System.out.println(separator);
    }

    /**
     * Formats the string ready for printing (adds bars and arranges the output)
     * @param s [String] the string to pad
     * @param linelength [int] how long the line should be
     * @return [String] the padded string (e.g. "|   example   |")
     */
    private static String pad(String s, int linelength){
        String padded = "|";
        int padding = linelength - s.length() - 2;

        padded += " ".repeat((padding / 2));
        padded += s;
        padded += " ".repeat((padding + 1) / 2);
        padded += "|";

        return padded;
    }

    /**
     * Formats a time in ms
     * @param nanos [long] the raw time
     * @return [String] the time in ms
     */
    private static String ms(long nanos){
        return String.format("%.3f ms", nanos / 1e6);
    }
}

class ReadFile{
    /**
     * Reads and returns the contents of a file
     * @param fileName [String] the name and location of the file if needed. E.g. "input.txt" or "foo/bar.txt"
     * @return [String[]] returns the contents of the file
     */
    public static String[][] readFile(String fileName) throws IOException{
        List<String> rawLines = Files.readAllLines(Path.of(fileName));
        return cleanInput(rawLines);
    }

    /**
     * Cleans the input based on how the puzzle gives it. May have to change here, 
     * for example if the whitespace is important to the input
     * @param uncleanedInput [List] the raw input list of all of the lines
     * @return [String[]] the cleaned input ready to be used
     */
    private static String[][] cleanInput(List<String> uncleanedInput){
        ArrayList<String[]> cleanedInput = new ArrayList<String[]>();

        // Cleaning the input
        for (int i = 0; i < uncleanedInput.size(); i++){
            String current = uncleanedInput.get(i);
    
            if (uncleanedInput.get(i).isEmpty()){
                continue;
            }

            ArrayList<String> row = new ArrayList<String>();
            for (char character : current.toCharArray()){
                row.add(String.valueOf(character));
            }

            cleanedInput.add(row.toArray(new String[0]));
        }

        return cleanedInput.toArray(new String[0][0]);
    }
}
