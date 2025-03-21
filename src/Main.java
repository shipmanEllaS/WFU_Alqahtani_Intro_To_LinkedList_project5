/**********************************************************************************************
 * @file : Main.java
 * @description : Sorts a file of video games and prints the sorted list of video games in a
 *                file titled "sortedDataset.txt".
 * @author : Ella Shipman
 * @date : 21 March 2025
 *********************************************************************************************/

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {//TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        FileInputStream movies = null;
        try {
            movies = new FileInputStream("C:/Users/lminn/Downloads/vgsales.csv");
        } catch (FileNotFoundException e) {
            System.out.println("File not found!");
            System.exit(1);
        }
        Scanner VGReader = new Scanner(movies);

        String line;
        String[] data;
        LinkedList gamesList = new LinkedList();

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

            Game newGame = new Game(Integer.parseInt(data[0]), data[1],  data[2], Integer.parseInt(data[3]), data[4],
                    data[5], Double.parseDouble(data[6]),Double.parseDouble( data[7]), Double.parseDouble(data[8]),
                    Double.parseDouble(data[9]), Double.parseDouble(data[10]));

            gamesList.append(newGame);
        }
        VGReader.close();

        Sort(gamesList);

        FileOutputStream outputGameFile = null;
        try {
            outputGameFile = new FileOutputStream("src/sortedDataset.txt");
        } catch (FileNotFoundException e) {
            System.out.println("Output file not found");
            System.exit(1);
        }

        PrintWriter gameWriter = new PrintWriter(outputGameFile);

        //Printing
        Node curr = gamesList.head;
        while (curr != null) {
            gameWriter.println(curr.data.toString());
            curr = curr.next;
        }

        //Flushing and closing output file
        gameWriter.flush();
        gameWriter.close();
    }

    /*  --------------------------------------------------------------------------------------
     *   Sort - Sorts a linked list based on CompareRankingComparator.
     *   games : the list of games
     */
    public static void Sort(LinkedList games) {
        GameRankingComparator gameCompare = new GameRankingComparator();
        Node prev = games.head;
        Node curr = games.head.next;

        while (!isSorted(games, gameCompare)) {
            while (curr != null) {
                if (gameCompare.compare(prev.data, curr.data) < 0) {
                    swap(prev, curr);
                }
                prev = prev.next;
                curr = curr.next;
            }
            prev = games.head;
            curr = games.head.next;
        }
    }

    /*  --------------------------------------------------------------------------------------
     *   isSorted - Checks if a linked list is sorted based on GameRankingComparator. Returns
     *              a boolean.
     *   games : the list of games
     *   GComparing : the object that compares nodes in the linked list
     */
    public static boolean isSorted(LinkedList games, GameRankingComparator GComparing) {
        Node n1 = games.head;
        Node n2 = games.head.next;

        if (n1 == null) { return true; }

        while (n2 != null) {
            if (GComparing.compare(n1.data, n2.data) < 0) {
                return false;
            }
            n1 = n1.next;
            n2 = n2.next;
        }
        return true;
    }

    /*  --------------------------------------------------------------------------------------
     *   swap - Swaps the positions of two nodes in a linked list.
     *   n1 : the first node
     *   n2 : the second node
     */
    public static void swap(Node n1, Node n2) {
        Game temp = n1.data;
        n1.data = n2.data;
        n2.data = temp;
    }
}