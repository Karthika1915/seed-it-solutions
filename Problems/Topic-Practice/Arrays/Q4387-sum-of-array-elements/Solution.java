/**
 * Problem: Q4387 - Sum of Array elements
 * Category: Arrays
 * Difficulty: Easy
 * Level: Topic Practice
 * Track: CCD
 * Tags: Array, Summation, Searching
 * Platform: SEED-IT Platform (https://seed-it.com)
 * Date Solved: 2026-12-23
 * Language: java
 * Test Cases: 30 / 30 Passed (100%)
 */

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        // your code goes here
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int n=sc.nextInt();
        int[] arr=new int[n];
        int sum=0;
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            sum+=arr[i];
        }
        System.out.print(sum);
    }
}
