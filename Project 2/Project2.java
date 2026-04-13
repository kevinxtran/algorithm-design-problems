// Kevin Tran
// Project 2
// 11/08/2021
// Adjusting Raw Data

import java.util.*;
import java.io.*;

public class Project2 {
  public static void main(String[] args) throws FileNotFoundException {
    File file = new File("input.txt"); //Open input.txt file
    Scanner sc = new Scanner(file); //Declare a scanner class to read file data
    int N = sc.nextInt(); //Store number of elements into an array

    ArrayList < Integer > ratings = new ArrayList < Integer > (N); //Declare arraylist for ratings to be placed
    ArrayList < Integer > values = new ArrayList < Integer > (N); //Declare arraylist for values to be placed

    for (int x = 0; x < N; x++) {
      ratings.add(sc.nextInt()); //Go through file and appending values into ratings
      values.add(1); //Appending values as 1 (so they can all be at least 1)
    }
    sc.close(); //Close scanner

    for (int x = 0; x < N; x++) { //Go through ratings
      for (int i = x; i >= 0; i--) {
        if (i - 1 >= 0) {
          if (ratings.get(i) > ratings.get(i - 1)) {
            values.set(i, Math.max(values.get(i), values.get(i - 1) + 1)); //Confirm that rating i is higher than the rating i-1, meaning value i must be higher than value i-1
          }
        }
        if (i + 1 < N) {
          if (ratings.get(i) > ratings.get(i + 1)) {
            values.set(i, Math.max(values.get(i), values.get(i + 1) + 1)); //Confirm that rating i is higher than rating i+1, meaning value i must be greater than value i+1
          }
        }
      }
    }

    int sum = 0; //Initialize variable for sum
    for (int x = 0; x < N; x++) { //Go through the values
      sum += values.get(x); //Add value
    }

    System.out.println(sum); //Print sum of calculated values

  }
}