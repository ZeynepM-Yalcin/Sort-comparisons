import java.util.*;
import java.io.*;
import java.nio.*;


public class coursework {
    public static int cardCompare(String card1, String card2) {
        String suits = "HCDS";

        int card1Int = Integer.parseInt(card1.substring(0, card1.length() - 1)); 
        int card2Int = Integer.parseInt(card2.substring(0, card2.length() - 1)); 
        
        char suit1 = card1.charAt(card1.length() - 1); 
        char suit2 = card2.charAt(card2.length() - 1); 

        int suitPriority = suits.indexOf(suit1) - suits.indexOf(suit2);

 
        if (suitPriority == 0) {
    
            if (card1Int > card2Int) {
                return 1;
            } else if (card2Int > card1Int) {
                return -1;
            } else {
                return 0;
            }
        } else if (suitPriority > 0) {
            return 1;
        } else {
            return -1;
        }
    }
    public static ArrayList<String> bubbleSort(ArrayList<String> array){
        ArrayList<String> sortedArray = new ArrayList<>(array);

        boolean swapping;
        for (int i = 0; i < sortedArray.size()-1; i++){
            swapping = false;
            for (int j = 0; j < array.size()-i-1; j++){
                if (cardCompare(sortedArray.get(j), sortedArray.get(j+1)) == 1) {
                    String temp = sortedArray.get(j);
                    sortedArray.set(j, sortedArray.get(j + 1));
                    sortedArray.set(j + 1, temp);
                    
                    swapping=true;
                }
                    
        }
        if (!swapping) break;
    }
        return sortedArray;
    }

    public static ArrayList<String> mergeSort(ArrayList<String> array){
        int size = array.size();
        int middle = size / 2;
        if (size <= 1) {
            return array;
        }

        ArrayList<String> left = new ArrayList<>(array.subList(0, middle));
        ArrayList<String> right = new ArrayList<>(array.subList(middle, size));

        return sorted(mergeSort(left), mergeSort(right));
    }

    private static ArrayList<String> sorted(ArrayList<String> left, ArrayList<String> right) {
        ArrayList<String> sortedArray = new ArrayList<>();
        int i = 0, j = 0;
        int lsize = left.size();
        int rsize = right.size();

        while (i < lsize && j < rsize) {
            if (cardCompare(left.get(i), right.get(j)) <= 0) {
                sortedArray.add(left.get(i));
                i++;
            } else {
                sortedArray.add(right.get(j));
                j++;
            }
        }
        while (i < lsize) {
            sortedArray.add(left.get(i));
            i++;
        }

        while (j < rsize) {
            sortedArray.add(right.get(j));
            j++;
        }
        return sortedArray;
    }
    public static long measureBubbleSort(String filename) throws IOException {
        long bubbleTime = 0;
        try {
            BufferedReader r = new BufferedReader(new FileReader(filename));           
            ArrayList<String> array = new ArrayList<>();
            String line;
            while ((line = r.readLine()) != null) {
                array.add(line.trim());
            }
            r.close();
            long startTime = System.nanoTime();
            bubbleSort(array);
            long endTime = System.nanoTime();
            bubbleTime = (endTime - startTime) / 1_000_000;
        } catch (IOException ioe) {
            System.out.println("Error reading file: " + ioe.getMessage());
        }
        return bubbleTime;
    }
    public static long measureMergeSort(String filename) throws IOException{
        long mergeTime = 0;
        try {
            BufferedReader r = new BufferedReader(new FileReader(filename));           
            ArrayList<String> array = new ArrayList<>();
            String line;
            while ((line = r.readLine()) != null) {
                array.add(line.trim());
            }
            r.close();
            long startTime = System.nanoTime();
            mergeSort(array);
            long endTime = System.nanoTime();
            mergeTime = (endTime - startTime) / 1_000_000;
        } catch (IOException ioe) {
            System.out.println("Error reading file: " + ioe.getMessage());
        }
        return mergeTime;
    }
    
    public static void sortComparison(String[] filenames) throws IOException{
        try{
            File f = new File("sortComparison.csv");
            FileWriter myWriter = new FileWriter(f);

            StringBuilder header = new StringBuilder("");
            for (String filename : filenames) {
                BufferedReader myReader = new BufferedReader(new FileReader(filename));
                int lines = 0;
                while (myReader.readLine() != null) {
                    lines++;
                }
                myReader.close(); 
                header.append(", ").append(lines);
            }
            myWriter.write(header.toString().stripTrailing() + "\n");

            myWriter.write("bubbleSort");
            for (String i: filenames){
                myWriter.write(", " + measureBubbleSort(i));
            }
            myWriter.write("\n");
            myWriter.write("mergeSort");
            for (String i: filenames){
                myWriter.write(", " +measureMergeSort(i));
            }
            myWriter.close();
        }catch (IOException ioe){
            System.out.println("Error reading files: " + ioe.getMessage());
        }
    }
    public static void main(String[] args) {
        cardCompare("13C", "12C"); 
        ArrayList<String> array = new ArrayList<>(List.of("4H", "3S", "7S", "8C", "2D", "3H"));
        bubbleSort(array); 
        mergeSort(array);
        try {
            measureBubbleSort("sort10000.txt");
        } catch (IOException ioe) {
            System.out.println("Unhandled IOException: " + ioe.getMessage());
        }
        try {
            measureMergeSort("sort10000.txt");
        } catch (IOException ioe) {
            System.out.println("Unhandled IOException: " + ioe.getMessage());
        }
    
        try {
            sortComparison(new String[]{"sort10.txt", "sort100.txt", "sort10000.txt"});
        } catch (IOException ioe) {
            System.out.println("Unhandled IOException: " + ioe.getMessage());
        }
    }
    
}
