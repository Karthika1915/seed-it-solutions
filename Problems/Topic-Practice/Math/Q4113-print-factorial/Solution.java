/**
 * Problem: Q4113 - Print factorial
 * Category: Math
 * Difficulty: Easy
 * Level: Topic Practice
 * Track: CCD
 * Tags: Factorial, BigInteger, Do-while loop, Control Flow
 * Platform: SEED-IT Platform (https://seed-it.com)
 * Date Solved: 2026-12-16
 * Language: java
 * Test Cases: 30 / 30 Passed (100%)
 */

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        // your code goes here
        Scanner sc=new Scanner(System.in);
        long fact=sc.nextInt();
        int n=sc.nextInt();
        int i=1;
        do{
            fact=fact*i;
            i++;
        }while(i<=n);
        System.out.println(fact);

    }
}
