import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Day2{    
    public static void main(String[] args) throws IOException{
        String[] testInput = ReadFile.readFile("test.txt");
        String[] input = ReadFile.readFile("input.txt");
        
        long start = System.nanoTime();
        long test1 = part1(testInput);
        long test1Time = System.nanoTime() - start;

        start = System.nanoTime();
        long real1 = part1(input);
        long real1Time = System.nanoTime() - start;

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

    private static long part1(String[] input){
        ArrayList<String> dirs = new ArrayList<String>(List.of("r", "o", "y", "g", "b", "v"));
        long total = 0;
        String currentPos = "r";
        for (int i = 0; i < input.length; i++){
            int change = dirs.indexOf(input[i]) - dirs.indexOf(currentPos);
            if (change < 1){
                change += 6;
            }
            total += change;

            currentPos = input[i];
        }
        
        return total;
    }

    private static long part2(String[] input){
        HashMap<String, Integer> colourCount = new HashMap<String, Integer>();
        ArrayList<String> order = new ArrayList<String>(List.of("r", "o", "y", "g", "b", "v"));

        for (String colour : input){
            colourCount.put(colour, colourCount.getOrDefault(colour, 0) + 1);
        }

        String location = "r";
        long total = 0L;

        if (colourCount.getOrDefault("r", 0) > 0){
            total += 6*colourCount.get("r"); // We start at red, so the furthest to go is the next red
            colourCount.remove("r");
        }
        do{
            String newLocation = maxDistance(location, colourCount.keySet().toArray(new String[0]), order);
            total += findDistance(location, newLocation, order);
            total += 6 * (colourCount.getOrDefault(newLocation, 0) - 1);
            colourCount.remove(newLocation);
            location = newLocation;
        }while(!colourCount.isEmpty());

        return total;
    }

    private static String maxDistance(String current, String[] possible, ArrayList<String> order){
        String maxInput = "";
        int distance = 0;
        
        for (String colour : possible){
            int potDist = findDistance(current, colour, order);
            if (potDist > distance){
                distance = potDist;
                maxInput = colour;
            }
        }
        return maxInput;
    }

    private static int findDistance(String location, String target, ArrayList<String> order){
        int difference = order.indexOf(target) - order.indexOf(location);

        if (difference > 0){
            return difference;
        }
        else {
            return order.size() + difference;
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
    public static String[] readFile(String fileName) throws IOException{
        List<String> rawLines = Files.readAllLines(Path.of(fileName));
        return cleanInput(rawLines);
    }

    /**
     * Cleans the input based on how the puzzle gives it. May have to change here, 
     * for example if the whitespace is important to the input
     * @param uncleanedInput [List] the raw input list of all of the lines
     * @return [String[]] the cleaned input ready to be used
     */
    private static String[] cleanInput(List<String> uncleanedInput){
        return uncleanedInput.get(0).split("");
    }
}