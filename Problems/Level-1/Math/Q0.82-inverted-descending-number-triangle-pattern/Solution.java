/**
 * Problem: Q0.82 - Inverted Descending Number Triangle Pattern
 * Category: Math
 * Difficulty: Beginner
 * Level: Level 1
 * Track: CCD
 * Tags: .c, programming
 * Platform: SEED-IT Platform (https://seed-it.com)
 * Date Solved: 2026-12-25
 * Language: java
 * Test Cases: 30 / 30 Passed (100%)
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
        int n=sc.nextInt();
        for(int i=n;i>=1;i--){
            for(int j=n;j>n-i;j--){
                System.out.print(j);

            }
            System.out.println();
        }
    }
}
