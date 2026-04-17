package P1;
import java.util.Scanner;
import java.io.*;
import java.util.Scanner;

public class BooksRecord {
    public static void BookData(AvailableBooks[]AB) {

    	try {
            FileWriter fw = new FileWriter("Books Record.txt", true); // append mode

            fw.write("\n-----------Books Record---------\n");

            for(int i = 0; i < AB.length; i++) {
                if(AB[i] != null) {
                    fw.write("Book Id: " + AB[i].BId + "\n");
                    fw.write("Book Title: " + AB[i].Title + "\n");
                    fw.write("Book Author: " + AB[i].Author + "\n");
                    fw.write("Category: " + AB[i].Subject + "\n");
                    fw.write("-------------------------\n");
                }
            }

            fw.close();
            System.out.println("Data written to file successfully.");

        } catch (IOException e) {
            System.out.println("Error writing to file.");
        }
    }
}
