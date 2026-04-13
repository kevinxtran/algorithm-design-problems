// Kevin Tran
// Project 3
// 11/30/2021
// Largest Sum Subarray

import java.util.*;
import java.io.*;

public class Project3{
    public static int DAC(int a[], int left, int mid, int right) //Split
    {
        int s = 0; //Initialize sum variable
        int leftside = Integer.MIN_VALUE; //Start with smallest value to see if any of the elements beat it to find biggest on left
        for (int i = mid; i >= left; i--) { //Traverse left side
            s += a[i];
            if (s > leftside)
                leftside = s;
        }
 
        s = 0;
        int rightside = Integer.MIN_VALUE; //Start with smallest value to see if any of the elements beat it to find biggest on right
        for (int i = mid + 1; i <= right; i++) { //Traverse right side
            s += a[i];
            if (s > rightside) //if sum is greater than value on right side, make right side value = to the sum
                rightside = s;
        }
 
        return Math.max(leftside + rightside,Math.max(leftside, rightside));
    }
    
    public static int maxSum(int a[], int left, int right)
    {
        if(left == right)
            return a[left];
        int mid = (left + right)/2;
        return Math.max(Math.max(maxSum(a, left, mid),maxSum(a, mid + 1, right)),DAC(a, left, mid, right));
    }
    
    public static void main (String[] args) throws 
    FileNotFoundException {
      File file = new File("input.txt"); //Open input.txt file
      Scanner sc = new Scanner(file); //Declare a scanner class to read file data
          int length=sc.nextInt(); 
            int[] a = new int[length];
            for(int i=0; i<length; i++)
                a[i] = sc.nextInt();
        System.out.println(maxSum(a, 0, length-1)); //Print Largest Sum Subarray
      sc.close(); //Close scanner
    }
}