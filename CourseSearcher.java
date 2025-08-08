import java.io.*;
import java.util.*;

/**
 * To use, place a .csv file of the Grade Distribution chart in the same directory as this file and run. Output will be to terminal.
 * Known bugs: Cross-listed courses with commas in the Subject column will break the program, they've been removed in my .csv file until a fix is implemented
 */

public class CourseSearcher {
    public static void main(String[] args) {
        try {
            List<String> list = new ArrayList<String>(); // the list to hold matching classes
            List<String> tracker = new ArrayList<String>(); // the list to track classes already added
            File file = new File("Grade Distribution.csv");
            Scanner sc = new Scanner(file);
            sc.useDelimiter(",");
            String line = sc.nextLine(); // skip first line with column names
            while(sc.hasNextLine()) { // run until EOF
                line = sc.nextLine();
                String[] arr = line.split(",");
                //.trim().replaceAll() is to clean input of extra quotation marks and whitespace for parsing to work
                String gpaStr = arr[6].trim().replaceAll("\"", "");
                double gpaNum = Double.parseDouble(gpaStr);
                String classSizeStr = arr[20].trim().replaceAll("\"", "");
                int classSizeNum = Integer.parseInt(classSizeStr);
                String creditHoursStr = arr[22].trim().replaceAll("\"", "");
                int creditHoursNum = Integer.parseInt(creditHoursStr);
                String levelStr = arr[3].trim().replaceAll("\"", "");
                int levelNum = Integer.parseInt(levelStr);
                String courseName = arr[2].trim().replaceAll("\"", "") + " " + levelStr;
                String courseFull = courseName + ": " + arr[4].trim().replaceAll("\"", "");
                String currentSem = arr[0].trim().replaceAll("\"", "") + arr[1].trim().replaceAll("\"", "");
                String covidSem = "2019-20Spring";

                if(levelNum < 4000 && gpaNum >= 3.5 && classSizeNum >= 75 && (creditHoursNum == 2 || creditHoursNum == 3) && !(currentSem.equals(covidSem))) {
                    if(!tracker.contains(courseName)) {
                        tracker.add(courseName);
                        list.add("\n" + courseFull + " (" + gpaNum + ")");
                    }
                }
            }
            // sort alphabetically and print list + size
            Collections.sort(list);
            System.out.println(list);
            System.out.println("Course count: " + list.size());
            sc.close();
        }
        catch(FileNotFoundException e) {
            System.out.println("File not found! Make sure the file is in the same directory as this program and that your .csv file is named 'Grade Distribution.csv' unless you've edited this program to change the file name input!");
        }
    }
}