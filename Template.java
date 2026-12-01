import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Template{    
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
        String[] workingInput = input.clone(); 
        
        return 0L;
    }

    private static long part2(String[] input){
        String[] workingInput = input.clone(); 
        
        return 0L;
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
        ArrayList<String> cleanedInput = new ArrayList<String>();

        // Cleaning the input
        for (int i = 0; i < uncleanedInput.size(); i++){
            if (uncleanedInput.get(i).isEmpty()){
                continue;
            }
            
            cleanedInput.add(uncleanedInput.get(i));
        }

        return cleanedInput.toArray(new String[0]);
    }
}
