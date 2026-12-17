/**
 * Problem: Q0.65 - Print Lowercase Alphabet N Times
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
        for (int i=1;i<=n;i++){
            for (char ch='a';ch<='z';ch++){
                System.out.print(ch+" ");
            }
        System.out.println();
        }
    }
}
