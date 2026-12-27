/**
 * Problem: Q0.167 - Print Even Digits in Reverse Order
 * Category: Math
 * Difficulty: Beginner
 * Level: Level 1
 * Track: CCD
 * Tags: .c, program
 * Platform: SEED-IT Platform (https://seed-it.com)
 * Date Solved: 2026-12-27
 * Language: java
 * Test Cases: 30 / 30 Passed (100%)
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
        int n=sc.nextInt();
        
        while(n>0){
            int rem=n%10;
            if(rem%2==0){
                System.out.print(rem+" ");
            }
            n/=10;
        }
    }
}
