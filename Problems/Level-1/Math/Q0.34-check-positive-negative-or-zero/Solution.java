/**
 * Problem: Q0.34 - Check Positive, Negative, or Zero
 * Category: Math
 * Difficulty: Beginner
 * Level: Level 1
 * Track: CCD
 * Tags: .c, programming
 * Platform: SEED-IT Platform (https://seed-it.com)
 * Date Solved: 2026-12-17
 * Language: java
 * Test Cases: 30 / 30 Passed (100%)
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
        int n=sc.nextInt();
        if (n>0){
            System.out.print("Positive");
        }else if (n<0){
            System.out.print("Negative");
        }else{
            System.out.println("Zero");
        }
    }
}
