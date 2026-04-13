// Kevin Tran
// Project 4
// 12/15/2021
// Largest Non-consecutive Subset Of Array

import java.util.*;
import java.io.*;

public class Project4 {
  public static void main(String[] args) throws 
  FileNotFoundException {
    File file = new File("input.txt"); //Open input.txt file
    Scanner sc = new Scanner(file); //Declare a scanner class to read file data
    int N = sc.nextInt(); //Store number of elements into an array

    int a[] = new int[N]; //Declare array to store N integers
    for (int i = 0; i < N; i++) { //Go through index
      a[i] = sc.nextInt(); //Scan the values from the file and store in array
    }
    sc.close(); //Close scanner

    int s1 = a[0], s2 = 0, c; //Initialize variables for max sum with previous element, max sum without previous element, and current max sum

    for (int i = 1; i < N; i++) {
      //Store current max excluding i 
      if (s1 > s2) {
        c = s1;
      } else {
        c = s2;
      }
      s1 = s2 + a[i]; //Update sum with previous element
      s2 = c; //Update sum without previous element
    }
    //Print output
    if (s1 > s2) {
      System.out.println(s1);
    } else {
      System.out.println(s2);
    }
  }
}