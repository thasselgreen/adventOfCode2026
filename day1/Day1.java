import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class Day1{    
    public static void main(String[] args) throws IOException{
        int[] testInput = ReadFile.readFile("test.txt");
        int[] input = ReadFile.readFile("input.txt");
        
        long[] testResults = parts(testInput);
        long[] realResults = parts(input);

        printOutput(testResults[0], testResults[1], 
            realResults[0], realResults[1],
            testResults[2], testResults[3],
            realResults[2], realResults[3]);
    }

    /**
     * Solves both parts and times them
     * @param input [int[]] the puzzle input
     * @return long[] {part1 result, part1 time, part2 result, part2 time}
     */
    private static long[] parts(int[] input){
        long start = System.nanoTime();
        
        HashMap<Integer, Integer> idCount = new HashMap<Integer, Integer>();   
        
        for (int element : input){
            idCount.put(element, idCount.getOrDefault(element, 0) + 1);
        }

        int[][] sortedArray = Sort.mergeSort(Sort.mapToArray(idCount));
        
        long part1Result = part1(sortedArray);
        long part1Finish = System.nanoTime();

        long part2Result = part2(sortedArray);

        long part1Time = part1Finish - start;
        long part2Time = System.nanoTime() - part1Finish;

        return new long[] {part1Result, part1Time, part2Result, part2Time};
    }

    /**
     * Solution to part 1. Gets the three highest elements of the sorted array by HashMap key
     * @param sortedArray [int[][]] sorted 2d array
     * @return [long] the three values for the highest occurences multiplied together
     */
    private static long part1(int[][] sortedArray){  
        int arrLength = sortedArray.length;

        return (long) sortedArray[arrLength - 1][0] * (long) sortedArray[arrLength - 2][0] * (long) sortedArray[arrLength - 3][0];
    }

    /**
     * Solution to part 2. Gets the three lowest elements of the sorted array by HashMap key
     * @param sortedArray [int[][]] sorted 2d array
     * @return [long] the three values for the lowest occurences multiplied together
     */
    private static long part2(int[][] sortedArray){
        return (long) sortedArray[0][0] * (long) sortedArray[1][0] * (long) sortedArray[2][0];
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
    public static int[] readFile(String fileName) throws IOException{
        List<String> rawLines = Files.readAllLines(Path.of(fileName));
        return cleanInput(rawLines);
    }

    /**
     * Cleans the input based on how the puzzle gives it. May have to change here, 
     * for example if the whitespace is important to the input
     * @param uncleanedInput [List] the raw input list of all of the lines
     * @return [String[]] the cleaned input ready to be used
     */
    private static int[] cleanInput(List<String> uncleanedInput){
        ArrayList<Integer> cleanedInput = new ArrayList<Integer>();

        // Cleaning the input and converting to int
        for (int i = 0; i < uncleanedInput.size(); i++){
            if (uncleanedInput.get(i).isEmpty()){
                continue;
            }
            
            cleanedInput.add(Integer.parseInt(uncleanedInput.get(i)));
        }

        return cleanedInput.stream().mapToInt(Integer::intValue).toArray();    }
}

class Sort{
    /**
     * To sort the HashMap, I'm converting to a 2d array that can be sorted.
     * The inner array = {key, value}
     * @param hashMap
     * @return [int[][]] the HashMap as an array
     */
    public static int[][] mapToArray(HashMap<Integer, Integer> hashMap){
        int[][] arr = new int[hashMap.keySet().size()][2];
        int index = 0;

        for (HashMap.Entry<Integer, Integer> entry : hashMap.entrySet()){
            arr[index][0] = entry.getKey(); 
            arr[index][1] = entry.getValue();
            index++;
        }
        
        return arr;
    }

    public static int[][] mergeSort(int[][] arr){
        if(arr.length <= 1)
            return arr;
        
        int midpoint = arr.length / 2;
        int[][] subArr1 = mergeSort(Arrays.copyOfRange(arr, 0, midpoint));
        int[][] subArr2 = mergeSort(Arrays.copyOfRange(arr, midpoint, arr.length));

        return merge(subArr1, subArr2);
    }

    private static int[][] merge(int[][] arr1, int[][] arr2){
        int[][] merged = new int[arr1.length + arr2.length][2];

        int i = 0, j = 0, k = 0;
        while ((i < arr1.length) && (j < arr2.length)){
            if (arr1[i][1] <= arr2[j][1]){
                merged[k] = arr1[i];
                i++; k++;
            }
            else{
                merged[k] = arr2[j];
                j++; k++;
            }
        }

        while (i < arr1.length) {
            merged[k++] = arr1[i++];
        }

        while (j < arr2.length) {
            merged[k++] = arr2[j++];
        }
        return merged;
    }
}