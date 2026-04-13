// Kevin Tran
// Project 1
// 10/08/2021
// PreProcessing for ProposeDispose

import java.util.*;
import java.io.*;

public class project1 {
        public static void main(String[] args) throws Exception {
                // Reading from input.txt file
                File file = new File("input.txt");
                Scanner p1 = new Scanner(file);
                int num = p1.nextInt();
                var theData = new int[num][num];
                // Sorting the array
                for (int x = 0; x < num; x++) {
                        int temp[] = new int[num];
                        for (int y = 0; y < num; y++) {
                                int a = p1.nextInt();
                                temp[a - 1] = y + 1;
                        }
                        theData[x] = temp;
                } 

                for (int x = 0; x < num; x++) {
                        for (int y = 0; y < num; y++) {
                                System.out.print(theData[x][y]+"\t");
                        }
                        System.out.println(" ");
                }
                // Close the file
                p1.close();
        }

}