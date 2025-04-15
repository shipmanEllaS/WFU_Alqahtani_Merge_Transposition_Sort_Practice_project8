/**********************************************************************************************
 * @file :  Main.java
 * @description : Sorts a list of games using two approaches: transposition sort and merge sort.
 *                Merge sort is stored in "sortedDataset.txt" and transposition sort is stored
 *                in "sortedDataset2.txt".
 * @author : Ella Shipman
 * @date : 15 April 2025
 *********************************************************************************************/

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    /*  --------------------------------------------------------------------------------------
     *   transpositionSort - Sorts a game arraylist via a transposition sorting method.
     *   a : the arraylist of games
     *   size : the size of a
     */
    public static void transpositionSort(ArrayList<Game> a, int size){
        GameRankingComparator gameCompare = new GameRankingComparator();
        boolean isSorted = false;

        while (!isSorted) {
            isSorted = true;
            for (int i = 0; i < size-1; i = i +2) {     //Even indices
                if (gameCompare.compare(a.get(i), a.get(i +1)) < 0) {
                    swap(a, i, i +1);
                    isSorted = false;
                }
            }
            for (int i = 1; i < size-1; i = i +2) {     //Odd indices
                if (gameCompare.compare(a.get(i), a.get(i +1)) < 0) {
                    swap(a, i, i +1);
                    isSorted = false;
                }
            }
        }
    }

    /*  --------------------------------------------------------------------------------------
     *   mergeSort - Sorts a game arraylist by splitting the list in half, sorting both halves,
     *               then comparing each half to construct the final sorted list. Recursive.
     *   a : the arraylist of games
     *   tmp : a list used for organizing a
     *   left : the left (minimum) index
     *   right : the right (maximum) index
     */
    public static void mergeSort(ArrayList<Game> a, ArrayList<Game> tmp, int left, int right){
        if (left == right) {        //singleton set
            return;
        } else {        //splitting the list into halves, then compare
            mergeSort(a, tmp, left, ((left+right)/2));
            mergeSort(a, tmp, (((left+right)/2) + 1), right);
            mergeSortedLists(a, tmp, left,((left+right)/2)+1, right);

        }
    }

    /*  --------------------------------------------------------------------------------------
     *   mergeSortedLists - Compares two sorted lists together to construct a final sorted list.
     *   a : the arraylist of games
     *   tmp : a list used for organizing a
     *   left : the left (minimum) index
     *   middle : the first element in the second list being compared
     *   right : the right (maximum) index
     */
    public static void mergeSortedLists(ArrayList<Game> a, ArrayList<Game> tmp, int left, int middle, int right){
        tmp.clear();
        GameRankingComparator gameCompare = new GameRankingComparator();
        int i =left;
        int j=middle;
        while (i<middle && j<=right) {      //compares the first half of the list to the second half
            if (gameCompare.compare(a.get(i), a.get(j))>0) {
                tmp.add(a.get(i));
                i++;
            } else {
                tmp.add(a.get(j));
                j++;
            }
        }
        while (!(j >= right) || j==right) {     //handles leftover elements in either half
            tmp.add(a.get(j));
            j++;
        }
        while (i==left || i<middle) {
            tmp.add(a.get(i));
            i++;
        }

        int num = left;
        while (!tmp.isEmpty() && num <= right) {        //update a with sorted parts
            a.set(num, tmp.get(0));
            tmp.removeFirst();
            num++;
        }
    }

    /*  --------------------------------------------------------------------------------------
     *   Main
     */
    public static void main(String [] args){
        ArrayList<Game> list=new ArrayList<Game>();   // list to be sorted
        ArrayList<Game> tmp=new ArrayList<Game>();   // temporary workspace

        //fill list
        fillList(list);

        //Create a copy from list for Transition sort
        ArrayList <Game> list2=new ArrayList<Game>();
        for(int i=0;i<list.size();i++)
            list2.add(list.get(i));

        // sort list using mergesort
        mergeSort(list, tmp, 0, (list.size()-1));
        printList(list, "src/sortedDataset.txt");

        //sort list2 using Bubble sort
        transpositionSort(list2, list2.size());
        printList(list2, "src/sortedDataset2.txt");
    }

    /*  --------------------------------------------------------------------------------------
     *   fillList - Fills a game arraylist's based on an input file
     *   list : the arraylist of games to be filled
     */
    public static void fillList(ArrayList<Game> list) {
        FileInputStream movies = null;
        try {
            movies = new FileInputStream("src/vgsales.csv");
        } catch (FileNotFoundException e) {
            System.out.println("File not found!");
            System.exit(1);
        }
        Scanner VGReader = new Scanner(movies);

        String line;
        String[] data;

        while (VGReader.hasNextLine()) {
            line = VGReader.nextLine();
            data = line.split("~");

            if (data[0].equals("Rank")) {
                line = VGReader.nextLine();
                data = line.split("~");
            }

            for (int i = 0; i < data.length; i++) {
                if ((data[i].equals("N/A")) && (i != 1) && (i != 2) && (i != 4) && (i != 5)) {
                    data[i] = "-1";
                }
            }

            try {
                Game newGame = new Game(Integer.parseInt(data[0]), data[1], data[2], Integer.parseInt(data[3]), data[4],
                        data[5], Double.parseDouble(data[6]), Double.parseDouble(data[7]), Double.parseDouble(data[8]),
                        Double.parseDouble(data[9]), Double.parseDouble(data[10]));
                list.add(newGame);
            } catch (Exception e) {
                System.out.println("Unable to process game! " + e);
            }
        }
        VGReader.close();
    }

    /*  --------------------------------------------------------------------------------------
     *   printList - Prints a game arraylist's contents in a file.
     *   list : the arraylist of games
     *   fileName : the name of the outputted file
     */
    public static void printList(ArrayList<Game> list, String fileName) {
        FileOutputStream outputGameFile = null;
        try {
            outputGameFile = new FileOutputStream(fileName);
        } catch (FileNotFoundException e) {
            System.out.println("Output file not found");
            System.exit(1);
        }

        PrintWriter gameWriter = new PrintWriter(outputGameFile);

        //Printing
        for (int i = 0; i < list.size(); i++) {
            gameWriter.println(list.get(i).toString());
        }

        //Flushing and closing output file
        gameWriter.flush();
        gameWriter.close();
    }

    /*  --------------------------------------------------------------------------------------
     *   swap - Swaps the positions of two elements in an arraylist.
     *   games : the arraylist of games
     *   index1 : the first element
     *   index2 : the second element
     */
    public static void swap(ArrayList<Game> games, int index1, int index2) {
        Game placeholder = new Game(games.get(index1));
        games.set(index1, new Game(games.get(index2)));
        games.set((index2), placeholder);
    }
}
