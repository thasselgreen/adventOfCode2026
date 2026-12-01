import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

import java.util.ArrayList;

public class Template{
    static final boolean TESTING = false;
    
    public static void main(String[] args){
        String[] input = new String[0];

        if (TESTING){
            input = ReadFile.readFile("test.txt");
        }
        else{
            input = ReadFile.readFile("input.txt");
        }
    
        System.out.println("Part 1: " + part1(input));
        System.out.println("Part 2: " + part2(input));
    
    }
    private static int part1(String[] input){
        return 0;
    }

    private static int part2(String[] input){
        return 0;
    }
}

class ReadFile{
    /**
     * Reads and returns the contents of a file
     * @param fileName [String] the name and location of the file if needed. E.g. "input.txt" or "foo/bar.txt"
     * @return [String[]] returns the contents of the file
     */
    public static String[] readFile(String fileName){
        File file = new File(fileName);
        ArrayList<String> fileContents = new ArrayList<String>();

        try{
            Scanner scanner = new Scanner(file);
            
            while (scanner.hasNextLine()){
                String line = scanner.nextLine().strip();
                if(line == ""){continue;}
                fileContents.add(line);
            }
            scanner.close();
        }
        catch (FileNotFoundException e){
            System.out.println("Couldn't find file: " + fileName);
            return new String[0];
        }
        
        return fileContents.toArray(new String[fileContents.size()]);
    }
}